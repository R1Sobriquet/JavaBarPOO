package models;

import java.util.ArrayList;
import java.util.List;

public class OpenBar {
    private String nom;
    private List<Biere> bieres;
    private List<Consommateur> clientsAutorises;
    private double caisse;

    public OpenBar(String nom) {
        this.nom = nom;
        this.bieres = new ArrayList<>();
        this.clientsAutorises = new ArrayList<>();
        this.caisse = 0;
    }

    // MÉTHODE MANQUANTE 1
    public boolean entrerDansLeBar(Consommateur client) {
        if (client.getAge() >= 18) {
            clientsAutorises.add(client);
            System.out.println("✅ " + client.getNom() + " entre dans le bar");
            return true;
        } else {
            System.out.println("❌ " + client.getNom() + " refusé (mineur)");
            return false;
        }
    }

    // MÉTHODE MANQUANTE 2
    public void afficherClientsAutorises() {
        System.out.println("Clients dans le bar: " + clientsAutorises.size());
        for (Consommateur client : clientsAutorises) {
            System.out.println("- " + client.getNom());
        }
    }

    // Reste de tes méthodes existantes...
    public void ajouterBiere(Biere biere) {
        bieres.add(biere);
    }

    public void servirClient(Consommateur client, String nomBiere) {
        if (!clientsAutorises.contains(client)) {
            System.out.println("❌ " + client.getNom() + " n'est pas dans le bar");
            return;
        }

        Biere biereChoisie = getBiere(nomBiere);
        if (biereChoisie == null) {
            System.out.println("❌ Bière non disponible");
            return;
        }

        if (biereChoisie.getQuantite() <= 0) {
            System.out.println("❌ Plus de stock");
            return;
        }

        if (client.payer(biereChoisie.getPrix())) {
            caisse += biereChoisie.getPrix();
            biereChoisie.servir();
            client.boire(biereChoisie);
        }
    }

    public List<String> consulterMenu() {
        List<String> menu = new ArrayList<>();
        System.out.println("=== MENU ===");
        for (Biere biere : bieres) {
            String info = biere.getInfo();
            menu.add(info);
            System.out.println(info);
        }
        return menu;
    }

    public Biere getBiere(String nom) {
        for (Biere biere : bieres) {
            if (biere.getNom().equalsIgnoreCase(nom)) {
                return biere;
            }
        }
        return null;
    }

    public void boire(int nbBieres) {
        int totalBu = 0;
        for (Biere biere : bieres) {
            while (biere.getQuantite() > 0 && totalBu < nbBieres) {
                biere.servir();
                totalBu++;
            }
            if (totalBu >= nbBieres) break;
        }
    }

    public boolean verifierStock(String nomBiere) {
        for (Biere biere : bieres) {
            if (biere.getNom().equalsIgnoreCase(nomBiere)) {
                return biere.getQuantite() > 0;
            }
        }
        return false;
    }
}