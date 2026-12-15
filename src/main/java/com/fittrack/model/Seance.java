package com.fittrack.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Séance d'entraînement composée d'activités
 */
public class Seance {

    private int id;
    private String nom;
    private LocalDate date;
    private List<Activite> activites;

    public Seance(String nom, LocalDate date) {
        this.nom = nom;
        this.date = date;
        this.activites = new ArrayList<>();
    }

    /**
     * Ajoute une activité à la séance
     */
    public void ajouterActivite(Activite activite) {
        activites.add(activite);
    }

    /**
     * Calcule la durée totale avec les streams Java 8+
     */
    public int getDureeTotale() {
        return activites.stream()
                .mapToInt(Activite::getDuree)
                .sum();
    }

    public int getNombreActivites() {
        return activites.size();
    }

    // Getters/Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Activite> getActivites() {
        return new ArrayList<>(activites);
    }

    @Override
    public String toString() {
        return String.format("Séance '%s' (%s) - %d activités, %d min",
                nom, date, getNombreActivites(), getDureeTotale());
    }
}