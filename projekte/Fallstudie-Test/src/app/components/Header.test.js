import { render, screen } from '@testing-library/react';
import Header from './Header';

describe('Header', () => {
  beforeEach(() => {
    render(<Header />);
  });

  test('zeigt den Namen der App', () => {
    expect(screen.getByRole('link', { name: 'Einkaufsliste App' })).toHaveAttribute('href', '/');
  });

  test('enthält die vorhandenen Navigationslinks', () => {
    expect(screen.getByRole('link', { name: 'Neue Liste erstellen' })).toHaveAttribute('href', '/register');
    expect(screen.getByRole('link', { name: 'Liste beitreten' })).toHaveAttribute('href', '/join');
    expect(screen.getByRole('link', { name: 'Einkaufsliste anzeigen' })).toHaveAttribute('href', '/list');
  });
});