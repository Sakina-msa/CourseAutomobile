/**
 * Tache representant une voiture : elle avance d'une distance egale a sa vitesse,
 * puis attend un delai fixe, jusqu'a la ligne d'arrivee.
 */
public class VoitureRunnable implements Runnable {
    private Participation participation;
    private double distanceTotale;
    private ClassementPartage classement;
    private long delaiMs;

    public VoitureRunnable(Participation participation, double distanceTotale,
                           ClassementPartage classement, long delaiMs) {
        this.participation = participation;
        this.distanceTotale = distanceTotale;
        this.classement = classement;
        this.delaiMs = delaiMs;
    }

    @Override
    public void run() {
        String nom = participation.getVoiture().getNom();
        int etape = 0;
        try {
            while (!participation.estArrivee()) {
                etape++;
                participation.avancer(distanceTotale, etape);
                System.out.printf("[%s] %.1f / %.1f km%n", nom, participation.getDistanceParcourue(), distanceTotale);
                if (participation.estArrivee()) {
                    classement.enregistrer(participation);
                } else {
                    Thread.sleep(delaiMs); // delai simule entre deux deplacements
                }
            }
        } catch (InterruptedException e) {
            System.out.println("[" + nom + "] interrompue.");
            Thread.currentThread().interrupt(); // on conserve l'information d'interruption
        }
    }
}
