import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Simulation concurrente d'une course : chaque voiture est une tache independante.
 * Deux strategies : un thread par voiture, ou un pool fixe de threads.
 */
public class SimulationConcurrente {
    private Course course;
    private long delaiMs;
    private ClassementPartage classement;

    public SimulationConcurrente(Course course, long delaiMs) {
        this.course = course;
        this.delaiMs = delaiMs;
        this.classement = new ClassementPartage();
    }

    /** Strategie 1 : un thread par voiture, attente avec join(). */
    public ResultatCourse executerAvecThreads() {
        afficherDepart("threads");
        List<Thread> threads = new ArrayList<>();
        for (Participation p : course.getParticipations()) {
            Thread t = new Thread(creerTache(p), p.getVoiture().getNom());
            threads.add(t);
            t.start(); // start() cree un nouveau thread qui execute run()
        }
        for (Thread t : threads) {
            try {
                t.join(); // attend la fin de chaque voiture
            } catch (InterruptedException e) {
                System.out.println("Attente interrompue.");
                Thread.currentThread().interrupt();
            }
        }
        return creerResultat();
    }

    /** Strategie 2 : pool fixe de threads avec ExecutorService. */
    public ResultatCourse executerAvecPool(int nombreThreads) {
        afficherDepart("pool de " + nombreThreads + " threads");
        ExecutorService pool = Executors.newFixedThreadPool(nombreThreads);
        for (Participation p : course.getParticipations()) {
            pool.submit(creerTache(p));
        }
        pool.shutdown(); // plus de nouvelles taches, celles en cours se terminent
        try {
            if (!pool.awaitTermination(5, TimeUnit.MINUTES)) {
                pool.shutdownNow(); // arret force si c'est trop long
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
        return creerResultat();
    }

    private VoitureRunnable creerTache(Participation p) {
        return new VoitureRunnable(p, course.getDistanceTotale(), classement, delaiMs);
    }

    private void afficherDepart(String strategie) {
        System.out.println("\n========== COURSE CONCURRENTE (" + strategie + ") ==========");
        System.out.println("Distance : " + course.getDistanceTotale() + " km");
        StringBuilder noms = new StringBuilder();
        for (Participation p : course.getParticipations()) {
            if (noms.length() > 0) noms.append(", ");
            noms.append(p.getVoiture().getNom());
        }
        System.out.println("Participants : " + noms);
    }

    /** Le classement est l'ordre reel d'arrivee enregistre par les threads. */
    private ResultatCourse creerResultat() {
        List<Participation> ordre = classement.getClassement();
        int maxEtapes = 0;
        for (Participation p : ordre) {
            maxEtapes = Math.max(maxEtapes, p.getTourArrivee());
        }
        return new ResultatCourse(ordre, maxEtapes);
    }

    public ClassementPartage getClassement() { return classement; }
}
