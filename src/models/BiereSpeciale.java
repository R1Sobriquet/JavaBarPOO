package models;

public abstract class BiereSpeciale extends Biere {
    private String origine;

    public BiereSpeciale(String nom, double prix, int degre, int quantite, String origine) {
        super(nom, prix, degre, quantite);
        this.origine = origine;
    }

    // Méthode abstraite que les sous-classes devront implémenter
    public abstract void boire();

    public String getOrigine() { return origine; }
    public void setOrigine(String origine) { this.origine = origine; }
}