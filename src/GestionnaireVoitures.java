import java.util.ArrayList;
import java.util.List;

/**
 * Gere la liste des voitures enregistrees.
 */
public class GestionnaireVoitures {
    private List<Voiture> voitures;
    private GestionnaireCourse gestionnaireCourse;

    public GestionnaireVoitures(GestionnaireCourse gc) {
        this.voitures = new ArrayList<>();
        this.gestionnaireCourse = gc;
    }

    public void ajouter(Voiture v) throws DonneeInvalideException {
        if (existe(v.getId())) {
            throw new DonneeInvalideException("L'identifiant " + v.getId() + " est deja utilise.");
        }
        voitures.add(v);
    }

    public List<Voiture> lister() {
        return new ArrayList<>(voitures);
    }

    /** Retourne la voiture correspondant a l'identifiant, ou null si elle n'existe pas. */
    public Voiture rechercher(String id) {
        for (Voiture v : voitures) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        return null;
    }

    public boolean existe(String id) {
        return rechercher(id) != null;
    }

    public void modifier(String id, String nom, String marque, double vitesse) throws DonneeInvalideException {
        verifierModifiable(id);
        Voiture v = rechercher(id);
        v.setVitesse(vitesse); // verifie d'abord la vitesse
        v.setNom(nom);
        v.setMarque(marque);
    }

    public void supprimer(String id) throws DonneeInvalideException {
        verifierModifiable(id);
        voitures.remove(rechercher(id));
    }

    /** Une voiture inscrite a une course non terminee ne peut etre ni modifiee ni supprimee. */
    private void verifierModifiable(String id) throws DonneeInvalideException {
        if (!existe(id)) {
            throw new DonneeInvalideException("Aucune voiture avec l'identifiant " + id + ".");
        }
        if (gestionnaireCourse.voitureEngagee(id)) {
            throw new DonneeInvalideException("La voiture " + id + " est inscrite a une course non terminee.");
        }
    }
}
