package models;

public class Maximator extends BiereSpeciale {
    private String avertissement;

    public Maximator() {
        super("Maximator", 5.0, 11, 20, "Allemagne");
        this.avertissement = "⚠️ ATTENTION : Bière très forte (11°) ! À consommer avec modération !";
    }

    @Override
    public void boire() {
        afficherAvertissement();
        System.out.println("Vous buvez une Maximator... Ça tourne un peu ! 🍺💫");
    }

    public void afficherAvertissement() {
        System.out.println(avertissement);
    }
}