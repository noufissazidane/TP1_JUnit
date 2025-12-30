

import org.example.Bibliotheque;
import org.example.Livre;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;


public class BibliothequeTest {

    @Test
    @DisplayName("Test des fonctionnalités de la bibliothèque")
    void testBibliotheque() {
        Bibliotheque biblio = new Bibliotheque();
        Livre l1 = new Livre("Java", "Auteur 1", LocalDate.of(2023, 1, 1), "ISBN1");
        Livre l2 = new Livre("Python", "Auteur 2", LocalDate.of(2022, 1, 1), "ISBN2");

        // Ajout
        biblio.ajouterLivre(l1);
        biblio.ajouterLivre(l2);
        assertEquals(2, biblio.getLivres().size());

        // Recherche par titre (Succès)
        assertEquals(l1, biblio.rechercherParTitre("JAVA")); // Test de l'ignoreCase

        // Recherche par titre (Echec - branche nulle)
        assertNull(biblio.rechercherParTitre("C++"));

        // Suppression
        biblio.retirerLivre(l1);
        assertEquals(1, biblio.getLivres().size());
        assertFalse(biblio.getLivres().contains(l1));
    }
}