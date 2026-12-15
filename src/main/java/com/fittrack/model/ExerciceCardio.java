package com.fittrack.model;

/**
 * Exercice de type cardio (course, vélo, natation...)
 */
public class ExerciceCardio extends Exercice {

    public ExerciceCardio(String nom, String description, int duree) {
        super(nom, description, duree);
    }

    /**
     * Méthode spécifique aux exercices cardio
     */
    public String getType() {
        return "CARDIO";
    }
}