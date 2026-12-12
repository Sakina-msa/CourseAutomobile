import java.util.Comparator;

/**
 * Regle de classement : tour d'arrivee, puis temps theorique (distance / vitesse),
 * puis identifiant de la voiture.
 */
public class ComparateurClassement implements Comparator<Participation> {
    private double distanceTotale;

    public ComparateurClassement(double distanceTotale) {
        this.distanceTotale = distanceTotale;
    }

    @Override
    public int compare(Participation a, Participation b) {
        int parTour = Integer.compare(a.getTourArrivee(), b.getTourArrivee());
        if (parTour != 0) {
            return parTour;
        }
        int parTemps = Double.compare(a.getTempsTheorique(distanceTotale), b.getTempsTheorique(distanceTotale));
        if (parTemps != 0) {
            return parTemps;
        }
        return a.getVoiture().getId().compareTo(b.getVoiture().getId());
    }
}
