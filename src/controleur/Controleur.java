package controleur;

import modele.*;
import vue.Ihm;

public class Controleur {
    private Ihm ihm;
    private Joueur joueur1;
    private Joueur joueur2;

    public Controleur(Ihm ihm) { this.ihm = ihm; }

    public void lancerJeu() {
        sIdentifier();
        int choixJeu = choisirJeu();
        boolean rejouer = true;
        while (rejouer) {
            gererPartie(creerJeu(choixJeu));
            rejouer = ihm.demanderRejouer();
        }
        consulterBilan();
    }

    private void sIdentifier() {
        joueur1 = new Joueur(ihm.demanderNom(1));
        joueur2 = new Joueur(ihm.demanderNom(2));
    }

    private int choisirJeu() { return ihm.demanderChoixJeu(); }

    private Jeu creerJeu(int choix) {
        return (choix == 1) ? new Morpion(joueur1, joueur2)
                : new Puissance4(joueur1, joueur2);
    }

    private void gererPartie(Jeu jeu) {
        boolean estMorpion = jeu instanceof Morpion;

        while (!jeu.estTerminee()) {
            ihm.afficherGrille(jeu.afficherGrille());
            Joueur courant = jeu.getJoueurCourant();
            boolean valide = false;

            while (!valide) {
                if (estMorpion) {
                    int[] coup = ihm.demanderCoupMorpion(courant.getNom());
                    valide = jeu.jouerCoup(coup[0], coup[1]);
                } else {
                    int col = ihm.demanderCoupPuissance4(courant.getNom());
                    valide = jeu.jouerCoup(col);
                }
                if (!valide) ihm.afficherMessage("Coup invalide ! Veuillez réessayer.");
            }

            if (!jeu.estTerminee()) jeu.changerJoueur();
        }

        ihm.afficherGrille(jeu.afficherGrille());
        Joueur vainqueur = jeu.getVainqueur();
        if (vainqueur != null) {
            vainqueur.incrementerScore();
            ihm.afficherVainqueur(vainqueur.getNom());
        } else {
            ihm.afficherVainqueur(null);
        }
    }

    private void consulterBilan() {
        ihm.afficherBilan(joueur1.getNom(), joueur1.getScore(),
                joueur2.getNom(), joueur2.getScore());
    }
}
