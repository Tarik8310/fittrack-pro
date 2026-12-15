package com.fittrack;

import com.fittrack.model.ExerciceSimple;
import com.fittrack.model.SeanceSimple;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class SeanceSimpleTest {

    private SeanceSimple seance;

    @BeforeEach
    void setUp() {
        // Exécuté avant chaque test
        seance = new SeanceSimple("Séance du matin", LocalDate.now());
    }

    @Test
    void testSeanceVide() {
        assertEquals(0, seance.getNombreExercices());
        assertEquals(0, seance.getDureeTotale());
    }

    @Test
    void testAjouterUnExercice() {
        ExerciceSimple exercice = new ExerciceSimple("Pompes", 10);

        seance.ajouterExercice(exercice);

        assertEquals(1, seance.getNombreExercices());
        assertEquals(10, seance.getDureeTotale());
    }

    @Test
    void testAjouterPlusieursExercices() {
        seance.ajouterExercice(new ExerciceSimple("Course", 30));
        seance.ajouterExercice(new ExerciceSimple("Vélo", 45));
        seance.ajouterExercice(new ExerciceSimple("Natation", 20));

        assertEquals(3, seance.getNombreExercices());
        assertEquals(95, seance.getDureeTotale());
    }
}