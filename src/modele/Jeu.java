package modele;

public abstract class Jeu {
    protected Joueur[] joueurs;
    protected int joueurCourantIndex;

    public Jeu(Joueur joueur1, Joueur joueur2) {
        joueurs = new Joueur[]{joueur1, joueur2};
        joueurCourantIndex = 0;
    }

    public Joueur getJoueurCourant() { return joueurs[joueurCourantIndex]; }

    public void changerJoueur() {
        joueurCourantIndex = (joueurCourantIndex + 1) % 2;
    }

    public abstract boolean jouerCoup(int... params);
    public abstract boolean estTerminee();
    public abstract Joueur getVainqueur();
    public abstract String afficherGrille();
    public abstract void reinitialiser();
}
