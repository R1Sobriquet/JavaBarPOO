package models;

public class Biere {
    private String nom;
    private double prix;
    private int degre;
    private int quantite;

    public Biere(String nom, double prix, int degre, int quantite) {
        this.nom = nom;
        this.prix = prix;
        this.degre = degre;
        this.quantite = quantite;
    }

    public void servir() {
        if (quantite > 0) {
            System.out.println("🍺 Une " + nom + " est servie ! (Prix: " + prix + "€)");
            quantite--;
        } else {
            System.out.println("❌ Désolé, plus de " + nom + " en stock !");
        }
    }

    public void diminuerStock(int nb) {
        if (quantite >= nb) {
            quantite -= nb;
            System.out.println("Stock de " + nom + " diminué de " + nb + ". Reste: " + quantite);
        } else {
            System.out.println("⚠️ Stock insuffisant pour " + nom);
        }
    }

    public String getInfo() {
        return "🍺 " + nom + " - " + prix + "€ - " + degre + "° - Stock: " + quantite;
    }

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public int getDegre() { return degre; }
    public void setDegre(int degre) { this.degre = degre; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
}