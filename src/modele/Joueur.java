package modele;

public class Joueur {
    private String nom;
    private int score;

    public Joueur(String nom) { // constructeur : appelé quand on fait new joueur ("exmp "Alice")
        this.nom = nom;
        this.score = 0;
    }

    public String getNom() { return nom; }
    public int getScore() { return score; }
    public void incrementerScore() { score++; }
}
