package models;

public class TripelKarmeliet extends BiereSpeciale {
    private String proverbe;

    public TripelKarmeliet() {
        super("Tripel Karmeliet", 4.5, 8, 15, "Belgique");
        this.proverbe = "🇧🇪 Proverbe belge: 'Une bonne bière est comme un bon ami, elle vous accompagne dans les bons et mauvais moments!'";
    }

    @Override
    public void boire() {
        System.out.println("Vous savourez une excellente Tripel Karmeliet ! 🍺");
    }

    public void tchin(boolean belgique) {
        if (belgique) {
            System.out.println("Santé ! Schol ! Gezondheid ! 🍻");
            System.out.println(proverbe);
        } else {
            System.out.println("Santé ! 🍻");
        }
    }
}