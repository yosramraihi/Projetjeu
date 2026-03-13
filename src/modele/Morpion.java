package modele;

public class Morpion extends Jeu {
    private char[][] grille;

    public Morpion(Joueur joueur1, Joueur joueur2) {
        super(joueur1, joueur2);
        grille = new char[3][3];
        initialiserGrille();
    }

    private void initialiserGrille() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                grille[i][j] = '.';
    }

    @Override
    public boolean jouerCoup(int... params) {
        int ligne = params[0] - 1;
        int col   = params[1] - 1;
        if (ligne < 0 || ligne > 2 || col < 0 || col > 2) return false;
        if (grille[ligne][col] != '.') return false;
        grille[ligne][col] = (joueurCourantIndex == 0) ? 'X' : 'O';
        return true;
    }

    @Override
    public boolean estTerminee() {
        if (getVainqueur() != null) return true;
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (grille[i][j] == '.') return false;
        return true;
    }

    @Override
    public Joueur getVainqueur() {
        for (int i = 0; i < 3; i++) {
            if (grille[i][0] != '.' && grille[i][0] == grille[i][1] && grille[i][1] == grille[i][2])
                return (grille[i][0] == 'X') ? joueurs[0] : joueurs[1];
            if (grille[0][i] != '.' && grille[0][i] == grille[1][i] && grille[1][i] == grille[2][i])
                return (grille[0][i] == 'X') ? joueurs[0] : joueurs[1];
        }
        if (grille[0][0] != '.' && grille[0][0] == grille[1][1] && grille[1][1] == grille[2][2])
            return (grille[0][0] == 'X') ? joueurs[0] : joueurs[1];
        if (grille[0][2] != '.' && grille[0][2] == grille[1][1] && grille[1][1] == grille[2][0])
            return (grille[0][2] == 'X') ? joueurs[0] : joueurs[1];
        return null;
    }

    @Override
    public String afficherGrille() {
        StringBuilder sb = new StringBuilder();
        sb.append("  1 2 3\n");
        for (int i = 0; i < 3; i++) {
            sb.append((i + 1)).append(" ");
            for (int j = 0; j < 3; j++) {
                sb.append(grille[i][j]);
                if (j < 2) sb.append("|");
            }
            sb.append("\n");
            if (i < 2) sb.append("  -----\n");
        }
        return sb.toString();
    }

    @Override
    public void reinitialiser() {
        initialiserGrille();
        joueurCourantIndex = 0;
    }
}
