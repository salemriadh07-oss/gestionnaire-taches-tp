public class Tache {
    private int id;
    private String titre;
    private String description;
    private int priorite;
    private boolean terminee;

    public Tache(int id, String titre, String description, int priorite) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.priorite = priorite;
        this.terminee = false;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getDescription() { return description; }
    public int getPriorite() { return priorite; }
    public boolean isTerminee() { return terminee; }

    public void marquerTerminee() {
        this.terminee = true;
    }

    @Override
    public String toString() {
        String etat = terminee ? "[TERMINEE]" : "[EN COURS]";
        return "#" + id + " " + etat + " (P" + priorite + ") " + titre + " - " + description;
    }
}