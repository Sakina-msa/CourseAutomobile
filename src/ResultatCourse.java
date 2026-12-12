import java.util.List;

/**
 * Resultat d'une course terminee : classement et nombre total de tours.
 */
public class ResultatCourse {
    private List<Participation> classement;
    private int nombreToursTotal;

    public ResultatCourse(List<Participation> classement, int nombreToursTotal) {
        this.classement = classement;
        this.nombreToursTotal = nombreToursTotal;
    }

    public List<Participation> getClassement() { return classement; }
    public Participation getGagnant() { return classement.get(0); }
    public int getNombreToursTotal() { return nombreToursTotal; }

    public String afficher() {
        StringBuilder sb = new StringBuilder("\n============ CLASSEMENT ============\n");
        int position = 1;
        for (Participation p : classement) {
            sb.append(String.format("%d. %-12s distance : %.1f km - arrivee au tour %d%n",
                    position, p.getVoiture().getNom(), p.getDistanceParcourue(), p.getTourArrivee()));
            position++;
        }
        sb.append("Gagnant : ").append(getGagnant().getVoiture().getNom()).append("\n");
        sb.append("Nombre total de tours : ").append(nombreToursTotal);
        return sb.toString();
    }
}
