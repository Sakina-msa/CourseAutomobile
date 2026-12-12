import java.util.Scanner;

/**
 * Interface console : affiche le menu et lit les saisies de l'utilisateur.
 */
public class MenuConsole {
    private Scanner scanner;
    private GestionnaireVoitures gestionnaireVoitures;
    private GestionnaireCourse gestionnaireCourse;

    public MenuConsole(GestionnaireVoitures gv, GestionnaireCourse gc) {
        this.scanner = new Scanner(System.in);
        this.gestionnaireVoitures = gv;
        this.gestionnaireCourse = gc;
    }

    public void lancer() {
        int choix = -1;
        while (choix != 0) {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            try {
                switch (choix) {
                    case 1: ajouterVoiture(); break;
                    case 2: afficherVoitures(); break;
                    case 3: rechercherVoiture(); break;
                    case 4: modifierVoiture(); break;
                    case 5: supprimerVoiture(); break;
                    case 6: configurerCourse(); break;
                    case 7: demarrerCourse(); break;
                    case 8: consulterResultats(); break;
                    case 9: demarrerCourseConcurrente(false); break;
                    case 10: demarrerCourseConcurrente(true); break;
                    case 0: System.out.println("Au revoir !"); break;
                    default: System.out.println("Erreur : choix invalide, entrez un nombre entre 0 et 10.");
                }
            } catch (DonneeInvalideException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }

    private void afficherMenu() {
        System.out.println("\n=========================================");
        System.out.println("      GESTION DE COURSES AUTOMOBILES");
        System.out.println("=========================================");
        System.out.println("1. Ajouter une voiture");
        System.out.println("2. Afficher les voitures");
        System.out.println("3. Rechercher une voiture");
        System.out.println("4. Modifier une voiture");
        System.out.println("5. Supprimer une voiture");
        System.out.println("6. Creer et configurer une course");
        System.out.println("7. Demarrer une course");
        System.out.println("8. Consulter les resultats");
        System.out.println("9. Demarrer une course en mode concurrent (threads)");
        System.out.println("10. Demarrer une course en mode concurrent (pool de 3 threads)");
        System.out.println("0. Quitter");
        System.out.println("=========================================");
    }

    private void ajouterVoiture() throws DonneeInvalideException {
        String id = lireTexte("Identifiant : ");
        String nom = lireTexte("Nom : ");
        String marque = lireTexte("Marque : ");
        double vitesse = lireDouble("Vitesse (km/tour) : ");
        gestionnaireVoitures.ajouter(new Voiture(id, nom, marque, vitesse));
        System.out.println("Voiture ajoutee avec succes.");
    }

    private void afficherVoitures() {
        if (gestionnaireVoitures.lister().isEmpty()) {
            System.out.println("Aucune voiture enregistree.");
            return;
        }
        for (Voiture v : gestionnaireVoitures.lister()) {
            System.out.println(v);
        }
    }

    private void rechercherVoiture() {
        Voiture v = gestionnaireVoitures.rechercher(lireTexte("Identifiant : "));
        System.out.println(v != null ? v.toString() : "Aucune voiture avec cet identifiant.");
    }

    private void modifierVoiture() throws DonneeInvalideException {
        String id = lireTexte("Identifiant de la voiture a modifier : ");
        String nom = lireTexte("Nouveau nom : ");
        String marque = lireTexte("Nouvelle marque : ");
        double vitesse = lireDouble("Nouvelle vitesse (km/tour) : ");
        gestionnaireVoitures.modifier(id, nom, marque, vitesse);
        System.out.println("Voiture modifiee.");
    }

    private void supprimerVoiture() throws DonneeInvalideException {
        gestionnaireVoitures.supprimer(lireTexte("Identifiant de la voiture a supprimer : "));
        System.out.println("Voiture supprimee.");
    }

    private void configurerCourse() throws DonneeInvalideException {
        if (gestionnaireVoitures.lister().size() < 2) {
            System.out.println("Erreur : ajoutez au moins 2 voitures avant de creer une course.");
            return;
        }
        String id = lireTexte("Identifiant de la course : ");
        String nom = lireTexte("Nom de la course : ");
        double distance = lireDouble("Distance totale (km) : ");
        Course course = gestionnaireCourse.creerCourse(id, nom, distance);

        System.out.println("Voitures disponibles :");
        afficherVoitures();
        while (true) {
            System.out.print("Identifiant de la voiture a inscrire (vide pour terminer) : ");
            String idVoiture = scanner.nextLine().trim();
            if (idVoiture.isEmpty()) {
                try {
                    course.valider();
                    break;
                } catch (DonneeInvalideException e) {
                    System.out.println("Erreur : " + e.getMessage());
                    continue;
                }
            }
            Voiture v = gestionnaireVoitures.rechercher(idVoiture);
            if (v == null) {
                System.out.println("Erreur : voiture introuvable.");
                continue;
            }
            try {
                gestionnaireCourse.inscrireVoiture(v);
                System.out.println(v.getNom() + " inscrite.");
            } catch (DonneeInvalideException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
        System.out.println("\nCourse configuree :");
        System.out.print(course.getInformations());
    }

    private void demarrerCourse() throws DonneeInvalideException {
        ResultatCourse resultat = gestionnaireCourse.demarrer();
        System.out.println(resultat.afficher());
    }

    private void demarrerCourseConcurrente(boolean avecPool) throws DonneeInvalideException {
        ResultatCourse resultat = gestionnaireCourse.demarrerConcurrent(avecPool);
        System.out.println(resultat.afficher());
    }

    private void consulterResultats() {
        ResultatCourse resultat = gestionnaireCourse.getDernierResultat();
        if (resultat == null) {
            System.out.println("Aucun resultat disponible.");
            return;
        }
        System.out.println(resultat.afficher());
    }

    // ---------- Lecture securisee des saisies ----------

    private String lireTexte(String invite) {
        while (true) {
            System.out.print(invite);
            String texte = scanner.nextLine().trim();
            if (!texte.isEmpty()) return texte;
            System.out.println("Erreur : la saisie ne peut pas etre vide.");
        }
    }

    private int lireEntier(String invite) {
        while (true) {
            System.out.print(invite);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez entrer un nombre entier.");
            }
        }
    }

    private double lireDouble(String invite) {
        while (true) {
            System.out.print(invite);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Erreur : veuillez entrer un nombre (ex. 20 ou 12.5).");
            }
        }
    }
}
