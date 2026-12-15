package com.fittrack.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests pour la classe ExerciceSimple
 */
public class ExerciceSimpleTest {

    @Test
    void testCreationExercice() {
        // Arrange (préparation)
        String nom = "Course";
        int duree = 30;

        // Act (action)
        ExerciceSimple exercice = new ExerciceSimple(nom, duree);

        // Assert (vérification)
        assertEquals("Course", exercice.getNom());
        assertEquals(30, exercice.getDuree());
    }

    @Test
    void testModificationDuree() {
        ExerciceSimple exercice = new ExerciceSimple("Vélo", 45);

        exercice.setDuree(60);

        assertEquals(60, exercice.getDuree());
    }

    @Test
    void testToString() {
        ExerciceSimple exercice = new ExerciceSimple("Natation", 40);

        String resultat = exercice.toString();

        assertTrue(resultat.contains("Natation"));
        assertTrue(resultat.contains("40"));
    }
}