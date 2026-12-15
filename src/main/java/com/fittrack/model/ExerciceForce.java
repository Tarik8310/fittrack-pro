package com.fittrack.model;

/**
 * Exercice de type force (musculation, pompes, tractions...)
 */
public class ExerciceForce extends Exercice {

    private int series;
    private int repetitions;

    public ExerciceForce(String nom, String description, int duree) {
        super(nom, description, duree);
        this.series = 0;
        this.repetitions = 0;
    }

    public ExerciceForce(String nom, String description, int duree,
                         int series, int repetitions) {
        super(nom, description, duree);
        this.series = series;
        this.repetitions = repetitions;
    }

    public String getType() {
        return "FORCE";
    }

    public int getSeries() {
        return series;
    }

    public int getRepetitions() {
        return repetitions;
    }

    @Override
    public String toString() {
        if (series > 0 && repetitions > 0) {
            return String.format("%s - %dx%d reps", super.toString(),
                    series, repetitions);
        }
        return super.toString();
    }
}