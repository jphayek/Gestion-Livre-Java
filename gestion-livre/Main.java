import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Catalogue catalogue = new Catalogue();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Menu Bibliothèque ===");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Afficher les livres");
            System.out.println("3. Rechercher un livre");
            System.out.println("4. Quitter");
            System.out.print("Choix : ");
            int choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("Titre : ");
                    String titre = scanner.nextLine();
                    System.out.print("Auteur : ");
                    String auteur = scanner.nextLine();
                    System.out.print("Année : ");
                    int annee = scanner.nextInt();
                    scanner.nextLine();

                    catalogue.ajouterLivre(new Livre(titre, auteur, annee));
                    System.out.println("✅ Livre ajouté !");
                    break;

                case 2:
                    catalogue.afficherLivres();
                    break;

                case 3:
                    System.out.print("Mot clé du titre : ");
                    String motCle = scanner.nextLine();
                    catalogue.rechercherLivre(motCle);
                    break;

                case 4:
                    System.out.println("👋 Fin du programme !");
                    return;

                default:
                    System.out.println("Choix invalide !");
            }
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Catalogue catalogue = new Catalogue();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Menu Bibliothèque ===");
            System.out.println("1. Ajouter un livre");
            System.out.println("2. Afficher les livres");
            System.out.println("3. Rechercher un livre");
            System.out.println("4. Quitter");
            System.out.print("Choix : ");
            int choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    System.out.print("Titre : ");
                    String titre = scanner.nextLine();
                    System.out.print("Auteur : ");
                    String auteur = scanner.nextLine();
                    System.out.print("Année : ");
                    int annee = scanner.nextInt();
                    scanner.nextLine();

                    catalogue.ajouterLivre(new Livre(titre, auteur, annee));
                    System.out.println("✅ Livre ajouté !");
                    break;

                case 2:
                    catalogue.afficherLivres();
                    break;

                case 3:
                    System.out.print("Mot clé du titre : ");
                    String motCle = scanner.nextLine();
                    catalogue.rechercherLivre(motCle);
                    break;

                case 4:
                    System.out.println("👋 Fin du programme !");
                    return;

                default:
                    System.out.println("Choix invalide !");
            }
        }
    }
}
