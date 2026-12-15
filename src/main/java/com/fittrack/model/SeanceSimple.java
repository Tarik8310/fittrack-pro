package com.fittrack.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Représente une séance d'entraînement contenant plusieurs exercices
 */
public class SeanceSimple {

    private String nom;
    private LocalDate date;
    private List<ExerciceSimple> exercices;

    public SeanceSimple(String nom, LocalDate date) {
        this.nom = nom;
        this.date = date;
        this.exercices = new ArrayList<>();
    }

    /**
     * Ajoute un exercice à la séance
     */
    public void ajouterExercice(ExerciceSimple exercice) {
        exercices.add(exercice);
    }

    /**
     * Calcule la durée totale de la séance
     * @return durée totale en minutes
     */
    public int getDureeTotale() {
        int total = 0;
        for (ExerciceSimple ex : exercices) {
            total += ex.getDuree();
        }
        return total;
    }

    /**
     * Retourne le nombre d'exercices
     */
    public int getNombreExercices() {
        return exercices.size();
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<ExerciceSimple> getExercices() {
        return new ArrayList<>(exercices); // copie défensive
    }

    @Override
    public String toString() {
        return String.format("Séance '%s' du %s - %d exercices (%d min)",
                nom, date, getNombreExercices(), getDureeTotale());
    }
}