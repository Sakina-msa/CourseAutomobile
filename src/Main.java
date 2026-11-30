/**
 * Point d'entree de l'application.
 *  - java Main         : mode interactif (menu)
 *  - java Main --auto  : mode automatique (course predefinie, sans saisie)
 */
public class Main {
    public static void main(String[] args) {
        GestionnaireCourses gestionnaire = new GestionnaireCourses();

        if (args.length > 0 && args[0].equals("--auto")) {
            lancerModeAutomatique(gestionnaire);
        } else {
            new Menu(gestionnaire).afficher();
        }
    }

    private static void lancerModeAutomatique(GestionnaireCourses gestionnaire) {
        System.out.println("=== MODE AUTOMATIQUE ===");
        gestionnaire.ajouterVoiture("V1", "Ferrari", "Ferrari", 20);
        gestionnaire.ajouterVoiture("V2", "BMW", "BMW", 15);
        gestionnaire.ajouterVoiture("V3", "Renault", "Renault", 10);

        gestionnaire.creerCourse("C1", "Grand Prix", 100);
        Course course = gestionnaire.getCourse();
        for (Voiture v : gestionnaire.getVoitures()) {
            course.inscrire(v);
        }
        course.afficherInfos();
        course.lancer();
        course.afficherResultats();
    }
}
