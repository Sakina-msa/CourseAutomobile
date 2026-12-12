/**
 * Represente une voiture dans une course : distance parcourue et tour d'arrivee.
 */
public class Participation {
    private Voiture voiture;
    private double distanceParcourue;
    private int tourArrivee; // 0 tant que la voiture n'est pas arrivee

    public Participation(Voiture voiture) {
        this.voiture = voiture;
        this.distanceParcourue = 0;
        this.tourArrivee = 0;
    }

    public Voiture getVoiture() { return voiture; }
    public double getDistanceParcourue() { return distanceParcourue; }
    public int getTourArrivee() { return tourArrivee; }

    public boolean estArrivee() {
        return tourArrivee > 0;
    }

    /** Fait avancer la voiture d'une distance egale a sa vitesse (distance plafonnee). */
    public void avancer(double distanceTotale, int numeroTour) {
        if (estArrivee()) {
            return; // une voiture arrivee ne progresse plus
        }
        distanceParcourue += voiture.getVitesse();
        if (distanceParcourue >= distanceTotale) {
            distanceParcourue = distanceTotale;
            tourArrivee = numeroTour;
        }
    }

    /** Temps d'arrivee theorique, utilise pour departager les ex aequo. */
    public double getTempsTheorique(double distanceTotale) {
        return distanceTotale / voiture.getVitesse();
    }
}
