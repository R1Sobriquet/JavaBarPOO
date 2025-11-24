# 🍺 Simulation de Gestion de Bar – Java (POO + UML)

## 📌 Description

Ce projet est une **simulation de gestion de bar** réalisée en Java.
Il illustre l’utilisation des **principes de base de la Programmation Orientée Objet (POO)** ainsi qu’une modélisation simple inspirée de l’UML.

L’application simule la consommation de bières par différents consommateurs, avec des bières spéciales et un mode *Open Bar*.

---

## 📁 Structure du Projet

```
/models
 ├── Biere.java             # Classe de base pour une bière
 ├── BiereSpeciale.java     # Hérite de Biere avec caractéristiques additionnelles
 ├── Maximator.java         # Exemple de bière spéciale
 ├── TripelKarmeliet.java   # Autre bière spéciale
 ├── Consommateur.java      # Représente un client qui consomme des bières
 ├── OpenBar.java           # Mode open bar avec règles spéciales
Main.java                   # Point d’entrée du programme
```

---

## 🎯 Objectifs pédagogiques

* Mettre en pratique :

  * **Héritage** (Biere → BiereSpeciale → Maximator, TripelKarmeliet)
  * **Encapsulation**
  * **Polymorphisme**
  * **Composition**
* Comprendre l’organisation d’un mini-système simulé en Java.

---

## 🔍 Fonctionnement général

* Un **Consommateur** peut boire plusieurs bières.
* Les bières sont définies dans différentes classes (ex : *Maximator*, *TripelKarmeliet*).
* Chaque bière possède des attributs (nom, degré d’alcool…).
* Le fichier `Main.java` lance la simulation.

---

## ▶️ Exécution

1. Compiler les fichiers Java :

```bash
javac models/*.java Main.java
```

2. Lancer la simulation :

```bash
java Main
```
---

## ✔️ Prérequis

* Java JDK 8+
* Un terminal ou IDE (VS Code, IntelliJ, Eclipse…)

