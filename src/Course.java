import java.util.ArrayList;
import java.util.List;

/**
 * Represente une course : sa configuration, ses participants et son etat.
 */
public class Course {
    private String id;
    private String nom;
    private double distanceTotale;
    private EtatCourse etat;
    private List<Participation> participations;

    public Course(String id, String nom, double distanceTotale) throws DonneeInvalideException {
        if (distanceTotale <= 0) {
            throw new DonneeInvalideException("La distance doit etre strictement positive.");
        }
        this.id = id;
        this.nom = nom;
        this.distanceTotale = distanceTotale;
        this.etat = EtatCourse.CONFIGUREE;
        this.participations = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public double getDistanceTotale() { return distanceTotale; }
    public EtatCourse getEtat() { return etat; }
    public List<Participation> getParticipations() { return participations; }

    /** Inscrit une voiture, en refusant les doublons. */
    public void ajouterVoiture(Voiture v) throws DonneeInvalideException {
        if (etat != EtatCourse.CONFIGUREE) {
            throw new DonneeInvalideException("La course a deja ete lancee.");
        }
        if (contientVoiture(v.getId())) {
            throw new DonneeInvalideException("La voiture " + v.getId() + " est deja inscrite.");
        }
        participations.add(new Participation(v));
    }

    public boolean contientVoiture(String idVoiture) {
        for (Participation p : participations) {
            if (p.getVoiture().getId().equals(idVoiture)) {
                return true;
            }
        }
        return false;
    }

    /** Verifie qu'il y a au moins deux participants. */
    public void valider() throws DonneeInvalideException {
        if (participations.size() < 2) {
            throw new DonneeInvalideException("Il faut au moins 2 voitures pour lancer la course.");
        }
    }

    public void demarrer() throws DonneeInvalideException {
        valider();
        etat = EtatCourse.EN_COURS;
    }

    public boolean toutesArrivees() {
        for (Participation p : participations) {
            if (!p.estArrivee()) {
                return false;
            }
        }
        return true;
    }

    public void terminer() {
        etat = EtatCourse.TERMINEE;
    }

    public String getInformations() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course [").append(id).append("] ").append(nom)
          .append(" - ").append(distanceTotale).append(" km - etat : ").append(etat).append("\n");
        sb.append("Participants (").append(participations.size()).append(") :\n");
        for (Participation p : participations) {
            sb.append("  ").append(p.getVoiture()).append("\n");
        }
        return sb.toString();
    }
}
