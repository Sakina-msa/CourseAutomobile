/**
 * Represente une voiture : ses caracteristiques permanentes.
 */
public class Voiture {
    private String id;
    private String nom;
    private String marque;
    private double vitesse; // en km par tour

    public Voiture(String id, String nom, String marque, double vitesse) throws DonneeInvalideException {
        if (vitesse <= 0) {
            throw new DonneeInvalideException("La vitesse doit etre strictement positive.");
        }
        this.id = id;
        this.nom = nom;
        this.marque = marque;
        this.vitesse = vitesse;
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public String getMarque() { return marque; }
    public double getVitesse() { return vitesse; }

    public void setNom(String nom) { this.nom = nom; }
    public void setMarque(String marque) { this.marque = marque; }

    public void setVitesse(double vitesse) throws DonneeInvalideException {
        if (vitesse <= 0) {
            throw new DonneeInvalideException("La vitesse doit etre strictement positive.");
        }
        this.vitesse = vitesse;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nom + " (" + marque + ") - " + vitesse + " km/tour";
    }
}
