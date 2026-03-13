package vue;

import java.util.Scanner;

public class Ihm {
    private Scanner scanner;

    public Ihm() { scanner = new Scanner(System.in); }

    public String demanderNom(int numeroJoueur) {
        String nom = "";
        while (nom.length() < 2) {
            System.out.print("Entrez le nom du joueur " + numeroJoueur + " : ");
            nom = scanner.nextLine().trim();
            if (nom.length() < 2)
                System.out.println("Nom invalide, veuillez renvoyer.");
        }
        return nom;
    }

    public int demanderChoixJeu() {
        System.out.println("\nChoisissez un jeu :");
        System.out.println("  1 - Morpion");
        System.out.println("  2 - Puissance 4");
        System.out.print("Votre choix : ");
        while (true) {
            try {
                int c = Integer.parseInt(scanner.nextLine().trim());
                if (c == 1 || c == 2) return c;
            } catch (NumberFormatException ignored) {}
            System.out.print("Choix invalide. Entrez 1 ou 2 : ");
        }
    }

    public int[] demanderCoupMorpion(String nomJoueur) {
        System.out.print(nomJoueur + " : à vous de jouer (ligne colonne, ex: 2 3) : ");
        while (true) {
            try {
                String[] p = scanner.nextLine().trim().split(" ");
                if (p.length == 2)
                    return new int[]{Integer.parseInt(p[0]), Integer.parseInt(p[1])};
            } catch (NumberFormatException ignored) {}
            System.out.print("Saisie invalide. Entrez ligne et colonne (1-3) : ");
        }
    }

    public int demanderCoupPuissance4(String nomJoueur) {
        System.out.print(nomJoueur + " : à vous de jouer (colonne 1-7) : ");
        while (true) {
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException ignored) {}
            System.out.print("Saisie invalide. Entrez un numéro de colonne (1-7) : ");
        }
    }

    public void afficherGrille(String grille)   { System.out.println(grille); }
    public void afficherMessage(String message) { System.out.println("⚠ " + message); }

    public void afficherVainqueur(String nom) {
        if (nom == null) System.out.println("\n★ Partie nulle !");
        else             System.out.println("\n★ " + nom + " a gagné !");
    }

    public boolean demanderRejouer() {
        System.out.print("\nVoulez-vous rejouer ? (o/n) : ");
        String r = scanner.nextLine().trim().toLowerCase();
        return r.equals("o") || r.equals("oui");
    }

    public void afficherBilan(String n1, int s1, String n2, int s2) {
        System.out.println("\n======= BILAN FINAL =======");
        System.out.println(n1 + " : " + s1 + " victoire(s)");
        System.out.println(n2 + " : " + s2 + " victoire(s)");
        if      (s1 > s2) System.out.println("Vainqueur global : " + n1 + " 🏆");
        else if (s2 > s1) System.out.println("Vainqueur global : " + n2 + " 🏆");
        else              System.out.println("Ex aequo !");
        System.out.println("===========================");
    }
}
