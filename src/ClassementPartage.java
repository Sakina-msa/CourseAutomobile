import java.util.ArrayList;
import java.util.List;

/**
 * Classement commun aux threads : les voitures y sont enregistrees
 * dans l'ordre reel de leur arrivee.
 * Les methodes sont synchronisees pour proteger la liste partagee.
 */
public class ClassementPartage {
    private List<Participation> ordreArrivee = new ArrayList<>();

    /** Enregistre une voiture a son arrivee, une seule fois. */
    public synchronized void enregistrer(Participation p) {
        if (!ordreArrivee.contains(p)) {
            ordreArrivee.add(p);
            System.out.println(p.getVoiture().getNom() + " franchit la ligne d'arrivee ! (position "
                    + ordreArrivee.size() + ")");
        }
    }

    /** Retourne une copie du classement actuel. */
    public synchronized List<Participation> getClassement() {
        return new ArrayList<>(ordreArrivee);
    }
}
