import java.util.Scanner;

public class Main {
    private static int lireEntier(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String ligne = scanner.nextLine().trim();
            try {
                return Integer.parseInt(ligne);
            } catch (NumberFormatException e) {
                System.out.println("Entree invalide, merci d'entrer un nombre.");
            }
        }
    }

    public static void main(String[] args) {
        GestionnaireTaches gestionnaire = new GestionnaireTaches();
        Scanner scanner = new Scanner(System.in);
        boolean actif = true;

        while (actif) {
            System.out.println("\n--- Gestionnaire de taches ---");
            System.out.println("1. Ajouter une tache");
            System.out.println("2. Afficher les taches");
            System.out.println("3. Marquer une tache comme terminee");
            System.out.println("4. Supprimer une tache");
            System.out.println("5. Quitter");

            int choix = lireEntier(scanner, "Choix : ");
            switch (choix) {
                case 1 -> {
                    System.out.print("Titre : ");
                    String titre = scanner.nextLine();
                    System.out.print("Description : ");
                    String desc = scanner.nextLine();
                    int prio = lireEntier(scanner, "Priorite (1-5) : ");
                    gestionnaire.ajouterTache(titre, desc, prio);
                    System.out.println("Tache ajoutee.");
                }
                case 2 -> gestionnaire.afficherTaches();
                case 3 -> {
                    int id = lireEntier(scanner, "ID de la tache : ");
                    System.out.println(gestionnaire.marquerTerminee(id) ? "Tache terminee." : "ID introuvable.");
                }
                case 4 -> {
                    int id = lireEntier(scanner, "ID de la tache : ");
                    System.out.println(gestionnaire.supprimerTache(id) ? "Tache supprimee." : "ID introuvable.");
                }
                case 5 -> actif = false;
                default -> System.out.println("Choix invalide.");
            }
        }
        scanner.close();
    }
}