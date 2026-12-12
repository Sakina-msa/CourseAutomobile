import java.util.List;

/**
 * Tests automatises de la version sequentielle (partie 1).
 * Renvoie un code de sortie non nul si un test echoue.
 */
public class TestsCourse {
    private static int echecs = 0;

    private static void verifier(boolean condition, String nomTest) {
        if (condition) {
            System.out.println("[OK]    " + nomTest);
        } else {
            System.out.println("[ECHEC] " + nomTest);
            echecs++;
        }
    }

    public static void main(String[] args) throws Exception {
        // Test 1 : creation d'une voiture
        Voiture v = new Voiture("V1", "Ferrari", "Ferrari", 20);
        verifier(v.getId().equals("V1") && v.getNom().equals("Ferrari") && v.getVitesse() == 20,
                "Test 1 - creation d'une voiture");

        // Test 2 : progression
        Participation p = new Participation(v);
        p.avancer(100, 1);
        verifier(p.getDistanceParcourue() == 20 && !p.estArrivee(), "Test 2 - progression");

        // Test 3 : detection de l'arrivee
        for (int tour = 2; tour <= 5; tour++) {
            p.avancer(100, tour);
        }
        verifier(p.estArrivee() && p.getDistanceParcourue() == 100 && p.getTourArrivee() == 5,
                "Test 3 - detection de l'arrivee");

        // Test 4 : validation des donnees
        boolean vitesseRefusee = false;
        try {
            new Voiture("V9", "X", "X", 0);
        } catch (DonneeInvalideException e) {
            vitesseRefusee = true;
        }
        boolean coursePasValide = false;
        try {
            Course c = new Course("C1", "Test", 100);
            c.ajouterVoiture(v);
            c.valider();
        } catch (DonneeInvalideException e) {
            coursePasValide = true;
        }
        verifier(vitesseRefusee && coursePasValide, "Test 4 - validation des donnees");

        // Test 5 : coherence du classement
        Course course = new Course("C2", "Grand Prix", 100);
        course.ajouterVoiture(new Voiture("V3", "Renault", "Renault", 10));
        course.ajouterVoiture(new Voiture("V1", "Ferrari", "Ferrari", 20));
        course.ajouterVoiture(new Voiture("V2", "BMW", "BMW", 15));
        course.demarrer();
        ResultatCourse r = new Simulation(course).executer();
        List<Participation> cl = r.getClassement();
        verifier(cl.get(0).getVoiture().getNom().equals("Ferrari")
                        && cl.get(1).getVoiture().getNom().equals("BMW")
                        && cl.get(2).getVoiture().getNom().equals("Renault")
                        && r.getNombreToursTotal() == 10,
                "Test 5 - coherence du classement");

        System.out.println(echecs == 0 ? "Tous les tests sont reussis." : echecs + " test(s) en echec.");
        if (echecs > 0) {
            System.exit(1);
        }
    }
}
