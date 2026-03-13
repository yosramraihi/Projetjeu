package modele;

public class Puissance4 extends Jeu {
    private static final int LIGNES   = 6;
    private static final int COLONNES = 7;
    private char[][] grille;

    public Puissance4(Joueur joueur1, Joueur joueur2) {
        super(joueur1, joueur2);
        grille = new char[LIGNES][COLONNES];
        initialiserGrille();
    }

    private void initialiserGrille() {
        for (int i = 0; i < LIGNES; i++)
            for (int j = 0; j < COLONNES; j++)
                grille[i][j] = '.';
    }

    @Override
    public boolean jouerCoup(int... params) {
        int col = params[0] - 1;
        if (col < 0 || col >= COLONNES) return false;
        for (int i = LIGNES - 1; i >= 0; i--) {
            if (grille[i][col] == '.') {
                grille[i][col] = (joueurCourantIndex == 0) ? 'R' : 'J';
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean estTerminee() {
        if (getVainqueur() != null) return true;
        for (int j = 0; j < COLONNES; j++)
            if (grille[0][j] == '.') return false;
        return true;
    }

    @Override
    public Joueur getVainqueur() {
        // Horizontal
        for (int i = 0; i < LIGNES; i++)
            for (int j = 0; j <= COLONNES - 4; j++) {
                char c = grille[i][j];
                if (c != '.' && c == grille[i][j+1] && c == grille[i][j+2] && c == grille[i][j+3])
                    return (c == 'R') ? joueurs[0] : joueurs[1];
            }
        // Vertical
        for (int i = 0; i <= LIGNES - 4; i++)
            for (int j = 0; j < COLONNES; j++) {
                char c = grille[i][j];
                if (c != '.' && c == grille[i+1][j] && c == grille[i+2][j] && c == grille[i+3][j])
                    return (c == 'R') ? joueurs[0] : joueurs[1];
            }
        // Diagonale descendante
        for (int i = 0; i <= LIGNES - 4; i++)
            for (int j = 0; j <= COLONNES - 4; j++) {
                char c = grille[i][j];
                if (c != '.' && c == grille[i+1][j+1] && c == grille[i+2][j+2] && c == grille[i+3][j+3])
                    return (c == 'R') ? joueurs[0] : joueurs[1];
            }
        // Diagonale montante
        for (int i = 3; i < LIGNES; i++)
            for (int j = 0; j <= COLONNES - 4; j++) {
                char c = grille[i][j];
                if (c != '.' && c == grille[i-1][j+1] && c == grille[i-2][j+2] && c == grille[i-3][j+3])
                    return (c == 'R') ? joueurs[0] : joueurs[1];
            }
        return null;
    }

    @Override
    public String afficherGrille() {
        StringBuilder sb = new StringBuilder();
        sb.append(" 1 2 3 4 5 6 7\n");
        for (int i = 0; i < LIGNES; i++) {
            sb.append("|");
            for (int j = 0; j < COLONNES; j++)
                sb.append(grille[i][j]).append("|");
            sb.append("\n");
        }
        sb.append(" ---------------\n");
        return sb.toString();
    }

    @Override
    public void reinitialiser() {
        initialiserGrille();
        joueurCourantIndex = 0;
    }
}
