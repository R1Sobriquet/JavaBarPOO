import models.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DÉMONSTRATION PROJET BAR ===\n");

        // OpenBar : Constructeur
        System.out.println("• OpenBar.Constructeur");
        OpenBar bar = new OpenBar("Le Bon Vivant");

        // Biere : Constructeur + OpenBar.ajouterBiere
        bar.ajouterBiere(new Biere("Jupiler", 2.5, 5, 10));
        bar.ajouterBiere(new Biere("Stella Artois", 3.0, 5, 8));
        bar.ajouterBiere(new Biere("Duvel", 4.0, 8, 5));

        // Héritage : Maximator et TripelKarmeliet
        bar.ajouterBiere(new Maximator());

        bar.ajouterBiere(new TripelKarmeliet());

        // OpenBar.consulterMenu
        System.out.println("\n• OpenBar.consulterMenu");
        bar.consulterMenu();

        // Consommateur : Constructeur
        Consommateur alice = new Consommateur("Alice", 25, 50.0);
        Consommateur bob = new Consommateur("Bob", 17, 30.0);
        Consommateur charlie = new Consommateur("Charlie", 30, 100.0);
        Consommateur diana = new Consommateur("Diana", 16, 20.0);
        Consommateur eric = new Consommateur("Eric", 21, 40.0);

        // OpenBar.entrerDansLeBar (vérification âge)
        System.out.println("\n• OpenBar.entrerDansLeBar");
        bar.entrerDansLeBar(alice);
        bar.entrerDansLeBar(bob);
        bar.entrerDansLeBar(charlie);
        bar.entrerDansLeBar(diana);
        bar.entrerDansLeBar(eric);

        // OpenBar.afficherClientsAutorises
        System.out.println("\n• OpenBar.afficherClientsAutorises");
        bar.afficherClientsAutorises();

        // OpenBar.servirClient
        System.out.println("\n• OpenBar.servirClient → Alice");
        bar.servirClient(alice, "Jupiler");

        System.out.println("\n• OpenBar.servirClient → Bob (refusé)");
        bar.servirClient(bob, "Stella Artois");

        // Polymorphisme : Maximator.boire (Override)
        System.out.println("\n• OpenBar.servirClient → Maximator.boire (Override)");
        bar.servirClient(charlie, "Maximator");

        // Polymorphisme : TripelKarmeliet.boire (Override)
        System.out.println("\n• OpenBar.servirClient → TripelKarmeliet.boire (Override)");
        bar.servirClient(eric, "Tripel Karmeliet");

        // TripelKarmeliet.tchin (méthode spécifique)
        System.out.println("\n• TripelKarmeliet.tchin");
        TripelKarmeliet tripel = (TripelKarmeliet) bar.getBiere("Tripel Karmeliet");
        if (tripel != null) {
            tripel.tchin(true);
        }

        // OpenBar.boire (agrégation)
        System.out.println("\n• OpenBar.boire");
        bar.boire(3);

        System.out.println("\n=== FIN ===");
    }
}