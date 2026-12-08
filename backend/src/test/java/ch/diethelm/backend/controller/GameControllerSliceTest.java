package ch.diethelm.backend.controller;

import ch.diethelm.backend.model.Game;
import ch.diethelm.backend.service.GameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GameController.class)
class GameControllerSliceTest {
    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private GameService service;

    @Test
    void list_serializesGames() throws Exception {
        Game game = Game.builder().id(7L).title("Portal")
                .releaseDate(LocalDate.of(2007, 10, 10)).build();
        when(service.getAllGames()).thenReturn(List.of(game));

        mvc.perform(get("/api/games"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(7))
                .andExpect(jsonPath("$[0].title").value("Portal"));

        verify(service).getAllGames();
    }

    @Test
    void unknownId_returns404() throws Exception {
        when(service.getGameById(99L)).thenThrow(new NoSuchElementException("Spiel fehlt"));

        mvc.perform(get("/api/games/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));

        verify(service).getGameById(99L);
    }

    @Test
    void create_validGame_returns201() throws Exception {
        Game saved = Game.builder().id(7L).title("Portal")
                .releaseDate(LocalDate.of(2007, 10, 10)).build();
        when(service.createGame(any(Game.class))).thenReturn(saved);

        mvc.perform(post("/api/games").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Portal\",\"releaseDate\":\"2007-10-10\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(7));

        verify(service).createGame(argThat(game -> game.getTitle().equals("Portal")
                && game.getReleaseDate().equals(LocalDate.of(2007, 10, 10))));
    }

    @Test
    void create_blankTitle_returns400WithoutCallingService() throws Exception {
        mvc.perform(post("/api/games").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"  \",\"releaseDate\":\"2007-10-10\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.title").exists());

        verifyNoInteractions(service);
    }

    @Test
    void create_futureDate_returns400WithoutCallingService() throws Exception {
        String body = "{\"title\":\"Portal\",\"releaseDate\":\"" + LocalDate.now().plusDays(1) + "\"}";

        mvc.perform(post("/api/games").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.releaseDate").exists());

        verifyNoInteractions(service);
    }

    @Test
    void delete_returns204() throws Exception {
        mvc.perform(delete("/api/games/7")).andExpect(status().isNoContent());

        verify(service).deleteGame(7L);
    }

    @Test
    void missingSearchParameter_returns400WithoutCallingService() throws Exception {
        mvc.perform(get("/api/games/search"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));

        verifyNoInteractions(service);
    }

    @Test
    void nonNumericId_returns400WithoutCallingService() throws Exception {
        mvc.perform(get("/api/games/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));

        verifyNoInteractions(service);
    }
}
