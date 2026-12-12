/**
 * Point d'entree de l'application.
 *  - java Main         : mode interactif (menu)
 *  - java Main --auto  : mode automatique (course predefinie, sans saisie)
 *  - java Main --concurrent : course predefinie en mode concurrent (threads puis pool)
 */
public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--auto")) {
            lancerModeAutomatique();
        } else if (args.length > 0 && args[0].equals("--concurrent")) {
            lancerModeConcurrent();
        } else {
            GestionnaireCourse gc = new GestionnaireCourse();
            GestionnaireVoitures gv = new GestionnaireVoitures(gc);
            new MenuConsole(gv, gc).lancer();
        }
    }

    private static void lancerModeAutomatique() {
        System.out.println("=== MODE AUTOMATIQUE ===");
        try {
            GestionnaireCourse gc = new GestionnaireCourse();
            GestionnaireVoitures gv = new GestionnaireVoitures(gc);
            gv.ajouter(new Voiture("V1", "Ferrari", "Ferrari", 20));
            gv.ajouter(new Voiture("V2", "BMW", "BMW", 15));
            gv.ajouter(new Voiture("V3", "Renault", "Renault", 10));

            Course course = gc.creerCourse("C1", "Grand Prix", 100);
            for (Voiture v : gv.lister()) {
                gc.inscrireVoiture(v);
            }
            System.out.print(course.getInformations());
            ResultatCourse resultat = gc.demarrer();
            System.out.println(resultat.afficher());
        } catch (DonneeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private static void lancerModeConcurrent() {
        try {
            GestionnaireCourse gc = new GestionnaireCourse();
            GestionnaireVoitures gv = new GestionnaireVoitures(gc);
            gv.ajouter(new Voiture("V1", "Ferrari", "Ferrari", 20));
            gv.ajouter(new Voiture("V2", "BMW", "BMW", 15));
            gv.ajouter(new Voiture("V3", "Renault", "Renault", 10));

            boolean[] strategies = {false, true}; // threads, puis pool
            for (boolean avecPool : strategies) {
                gc.creerCourse(avecPool ? "C2" : "C1", "Grand Prix", 100);
                for (Voiture v : gv.lister()) {
                    gc.inscrireVoiture(v);
                }
                System.out.println(gc.demarrerConcurrent(avecPool).afficher());
            }
        } catch (DonneeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
