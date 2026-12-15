package com.fittrack.model;

/**
 * Classe abstraite représentant un exercice physique.
 * Factorise le code commun à tous les exercices.
 */
public abstract class Exercice implements Activite {

    protected String nom;
    protected String description;
    protected int duree;

    public Exercice(String nom, String description, int duree) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        if (duree <= 0) {
            throw new IllegalArgumentException("La durée doit être positive");
        }

        this.nom = nom;
        this.description = description;
        this.duree = duree;
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public int getDuree() {
        return duree;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format("%s (%d min): %s", nom, duree, description);
    }
}