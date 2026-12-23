import java.util.ArrayList;
import java.util.List;

public class GestionnaireTaches {
    private final List<Tache> taches = new ArrayList<>();
    private int prochainId = 1;

    public void ajouterTache(String titre, String description, int priorite) {
        taches.add(new Tache(prochainId++, titre, description, priorite));
    }

    public void afficherTaches() {
        if (taches.isEmpty()) {
            System.out.println("Aucune tache enregistree.");
            return;
        }
        for (Tache t : taches) {
            System.out.println(t);
        }
    }

    public boolean marquerTerminee(int id) {
        for (Tache t : taches) {
            if (t.getId() == id) {
                t.marquerTerminee();
                return true;
            }
        }
        return false;
    }

    public boolean supprimerTache(int id) {
        return taches.removeIf(t -> t.getId() == id);
    }
}