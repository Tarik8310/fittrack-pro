package com.fittrack.model;

/**
 * Représente un exercice physique simple avec un nom et une durée.
 */
public class ExerciceSimple {

    private String nom;
    private int duree; // en minutes

    /**
     * Constructeur
     * @param nom le nom de l'exercice (ex: "Course à pied")
     * @param duree la durée en minutes
     */
    public ExerciceSimple(String nom, int duree) {
        this.nom = nom;
        this.duree = duree;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public int getDuree() {
        return duree;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    /**
     * Affiche les informations de l'exercice
     */
    @Override
    public String toString() {
        return nom + " - " + duree + " min";
    }
}