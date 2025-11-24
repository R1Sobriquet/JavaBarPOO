package models;

public class Consommateur {
    private String nom;
    private int age;
    private double budget;

    public Consommateur(String nom, int age, double budget) {
        this.nom = nom;
        this.age = age;
        this.budget = budget;
    }

    public void commander(String nomBiere) {
        System.out.println(nom + " commande une " + nomBiere);
    }

    public void boire(Biere biere) {
        System.out.println(nom + " boit une " + biere.getNom());
        if (biere instanceof BiereSpeciale) {
            ((BiereSpeciale) biere).boire();
        }
    }

    public boolean payer(double montant) {
        if (budget >= montant) {
            budget -= montant;
            System.out.println(nom + " paie " + montant + "€. Budget restant: " + budget + "€");
            return true;
        } else {
            System.out.println(nom + " n'a pas assez d'argent !");
            return false;
        }
    }

    public boolean verifierAge() {
        if (age >= 18) {
            System.out.println("✅ " + nom + " a " + age + " ans - Autorisé à consommer");
            return true;
        } else {
            System.out.println("❌ " + nom + " a " + age + " ans - Trop jeune pour boire !");
            return false;
        }
    }

    // Getters et Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
}