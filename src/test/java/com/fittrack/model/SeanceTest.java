package com.fittrack;

import com.fittrack.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de la classe Seance")
public class SeanceTest {

    private Seance seance;

    @BeforeEach
    void setUp() {
        seance = new Seance("Séance Full Body", LocalDate.now());
    }

    @Test
    @DisplayName("Une séance vide a une durée de 0")
    void testSeanceVide() {
        assertEquals(0, seance.getDureeTotale());
        assertEquals(0, seance.getNombreActivites());
    }

    @Test
    @DisplayName("On peut ajouter différents types d'activités")
    void testAjouterDifferentsTypesActivites() {
        // Polymorphisme : Activite peut être Cardio ou Force
        Activite cardio = new ExerciceCardio("Course", "5km", 30);
        Activite force = new ExerciceForce("Pompes", "4 séries", 15, 4, 20);

        seance.ajouterActivite(cardio);
        seance.ajouterActivite(force);

        assertEquals(2, seance.getNombreActivites());
        assertEquals(45, seance.getDureeTotale());
    }

    @Test
    @DisplayName("La durée totale est correctement calculée")
    void testCalculDureeTotale() {
        seance.ajouterActivite(new ExerciceCardio("Vélo", "10km", 25));
        seance.ajouterActivite(new ExerciceCardio("Course", "3km", 20));
        seance.ajouterActivite(new ExerciceForce("Squats", "Jambes", 10));

        assertEquals(55, seance.getDureeTotale());
    }
}