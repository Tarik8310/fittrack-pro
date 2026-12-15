package com.fittrack.model;

/**
 * Interface définissant le contrat pour toute activité physique
 */
public interface Activite {

    /**
     * @return le nom de l'activité
     */
    String getNom();

    /**
     * @return la durée en minutes
     */
    int getDuree();

    /**
     * @return une description textuelle de l'activité
     */
    String getDescription();
}