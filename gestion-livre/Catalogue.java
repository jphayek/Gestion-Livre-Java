import java.util.ArrayList;

public class Catalogue {
    private ArrayList<Livre> livres = new ArrayList<>();

    // Ajouter un livre
    public void ajouterLivre(Livre livre) {
        livres.add(livre);
    }

    // Afficher tous les livres
    public void afficherLivres() {
        if (livres.isEmpty()) {
            System.out.println("Aucun livre dans le catalogue.");
            return;
        }

        System.out.println("\n--- Catalogue des livres ---");
        for (Livre l : livres) {
            System.out.println("- " + l.getDescription());
        }
    }

    // Rechercher un livre par titre
    public void rechercherLivre(String motCle) {
        boolean trouve = false;
        for (Livre l : livres) {
            if (l.getTitre().toLowerCase().contains(motCle.toLowerCase())) {
                System.out.println("→ " + l.getDescription());
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Aucun livre trouvé pour : " + motCle);
        }
    }
}
