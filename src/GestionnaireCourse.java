/**
 * Gere la course courante (une seule a la fois) et le resultat de la derniere course.
 */
public class GestionnaireCourse {
    private Course courseCourante;
    private ResultatCourse dernierResultat;

    public GestionnaireCourse() {
        this.courseCourante = null;
        this.dernierResultat = null;
    }

    /** Cree une nouvelle course, qui remplace la precedente. */
    public Course creerCourse(String id, String nom, double distanceTotale) throws DonneeInvalideException {
        courseCourante = new Course(id, nom, distanceTotale);
        dernierResultat = null;
        return courseCourante;
    }

    public void inscrireVoiture(Voiture v) throws DonneeInvalideException {
        if (courseCourante == null) {
            throw new DonneeInvalideException("Aucune course configuree.");
        }
        courseCourante.ajouterVoiture(v);
    }

    /** Indique si une voiture est inscrite a une course non terminee. */
    public boolean voitureEngagee(String idVoiture) {
        return courseCourante != null
                && courseCourante.getEtat() != EtatCourse.TERMINEE
                && courseCourante.contientVoiture(idVoiture);
    }

    public ResultatCourse demarrer() throws DonneeInvalideException {
        if (courseCourante == null) {
            throw new DonneeInvalideException("Aucune course configuree.");
        }
        if (courseCourante.getEtat() == EtatCourse.TERMINEE) {
            throw new DonneeInvalideException("Cette course est deja terminee. Creez une nouvelle course.");
        }
        courseCourante.valider();
        courseCourante.demarrer();
        Simulation simulation = new Simulation(courseCourante);
        dernierResultat = simulation.executer();
        return dernierResultat;
    }

    /** Partie 2 : lance la course courante en mode concurrent (threads ou pool de 3 threads). */
    public ResultatCourse demarrerConcurrent(boolean avecPool) throws DonneeInvalideException {
        if (courseCourante == null) {
            throw new DonneeInvalideException("Aucune course configuree.");
        }
        if (courseCourante.getEtat() == EtatCourse.TERMINEE) {
            throw new DonneeInvalideException("Cette course est deja terminee. Creez une nouvelle course.");
        }
        courseCourante.valider();
        courseCourante.demarrer();
        SimulationConcurrente simulation = new SimulationConcurrente(courseCourante, 500);
        dernierResultat = avecPool ? simulation.executerAvecPool(3) : simulation.executerAvecThreads();
        courseCourante.terminer();
        return dernierResultat;
    }

    public Course getCourseCourante() { return courseCourante; }
    public ResultatCourse getDernierResultat() { return dernierResultat; }
}
