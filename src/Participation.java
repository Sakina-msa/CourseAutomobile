/**
 * Represente une voiture dans une course : sa distance parcourue
 * et le tour auquel elle a franchi la ligne d'arrivee.
 */
public class Participation {
    private Voiture voiture;
    private double distance;
    private int tourArrivee; // 0 tant que la voiture n'est pas arrivee

    public Participation(Voiture voiture) {
        this.voiture = voiture;
        this.distance = 0;
        this.tourArrivee = 0;
    }

    /** Fait avancer la voiture d'une distance egale a sa vitesse. */
    public void avancer(double distanceTotale, int tour) {
        if (estArrivee()) {
            return; // une voiture arrivee ne progresse plus
        }
        distance = distance + voiture.getVitesse();
        if (distance >= distanceTotale) {
            distance = distanceTotale; // distance plafonnee
            tourArrivee = tour;
        }
    }

    public boolean estArrivee() {
        return tourArrivee > 0;
    }

    public Voiture getVoiture() { return voiture; }
    public double getDistance() { return distance; }
    public int getTourArrivee() { return tourArrivee; }
}
