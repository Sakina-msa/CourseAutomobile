import java.util.ArrayList;
import java.util.List;

/**
 * Simulation sequentielle d'une course, tour par tour.
 */
public class Simulation {
    private Course course;
    private int nombreTours;

    public Simulation(Course course) {
        this.course = course;
        this.nombreTours = 0;
    }

    /** Fait avancer chaque voiture non arrivee et affiche la progression. */
    public void jouerTour() {
        nombreTours++;
        System.out.println("\n--- Tour " + nombreTours + " ---");
        for (Participation p : course.getParticipations()) {
            boolean dejaArrivee = p.estArrivee();
            p.avancer(course.getDistanceTotale(), nombreTours);
            System.out.printf("%-12s %6.1f / %.1f km%n", p.getVoiture().getNom(),
                    p.getDistanceParcourue(), course.getDistanceTotale());
            if (!dejaArrivee && p.estArrivee()) {
                System.out.println("  -> " + p.getVoiture().getNom() + " franchit la ligne d'arrivee !");
            }
        }
    }

    /** Lance la course jusqu'a l'arrivee de toutes les voitures et retourne le resultat. */
    public ResultatCourse executer() throws DonneeInvalideException {
        course.demarrer();
        System.out.println("\n===== DEPART : " + course.getNom() + " (" + course.getDistanceTotale() + " km) =====");
        while (!course.toutesArrivees()) {
            jouerTour();
        }
        course.terminer();
        List<Participation> classement = new ArrayList<>(course.getParticipations());
        classement.sort(new ComparateurClassement(course.getDistanceTotale()));
        return new ResultatCourse(classement, nombreTours);
    }

    public int getNombreTours() { return nombreTours; }
}
