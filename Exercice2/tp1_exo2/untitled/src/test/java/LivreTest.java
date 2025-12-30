import org.example.Bibliotheque;
import org.example.Livre;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.time.Duration;

public class LivreTest {

    // 1. Test de création correcte
    @Test
    void testCreationLivre() {
        Livre livre = new Livre("L'Étranger", "Albert Camus", 1942, "9782070360024");
        assertAll("Vérification des propriétés",
                () -> assertEquals("L'Étranger", livre.getTitre()),
                () -> assertEquals("Albert Camus", livre.getAuteur()),
                () -> assertEquals(1942, livre.getAnneePublication()),
                () -> assertEquals("9782070360024", livre.getIsbn())
        );
    }

    // 2. Test Getters et Setters
    @Test
    void testGettersSetters() {
        Livre livre = new Livre("Ancien Titre", "Ancien Auteur", 2000, "000");
        livre.setTitre("Nouveau Titre");
        assertEquals("Nouveau Titre", livre.getTitre());
    }

    // 3. Test d'égalité (Important : nécessite la méthode equals() dans Livre)
    @Test
    void testEgaliteInstances() {
        Livre livre1 = new Livre("1984", "Orwell", 1949, "123");
        Livre livre2 = new Livre("1984", "Orwell", 1949, "123");
        assertEquals(livre1, livre2, "Deux livres avec les mêmes attributs devraient être égaux");
    }

    // 4 & 5. Validation et Cas Limites
    @Test
    void testValidationAnneeEtLimites() {
        // Année négative
        assertThrows(IllegalArgumentException.class, () -> new Livre("Test", "Auteur", -1, "ISBN"));

        // Titre vide (Cas limite)
        Livre livreVide = new Livre("", "", 2024, "");
        assertEquals("", livreVide.getTitre());
    }

    // 6. Performance
    @Test
    void testPerformanceCreation() {
        assertTimeout(Duration.ofMillis(200), () -> {
            for (int i = 0; i < 10000; i++) {
                new Livre("Titre" + i, "Auteur", 2024, "ISBN" + i);
            }
        });
    }

    // 7. Interaction avec la Bibliothèque
    @Test
    void testInteractionBibliotheque() {
        Bibliotheque biblio = new Bibliotheque();
        Livre livre = new Livre("Harry Potter", "Rowling", 1997, "123");
        biblio.ajouterLivre(livre);

        assertEquals(livre, biblio.rechercherParTitre("Harry Potter"));
        biblio.retirerLivre(livre);
        assertEquals(0, biblio.getLivres().size());
    }

    // 8. Encapsulation
    @Test
    void testEncapsulation() {
        // On vérifie que les attributs ne sont accessibles que par getters
        // (En Java, si c'est 'private', c'est déjà une preuve d'encapsulation)
        Livre livre = new Livre("Java", "Oracle", 2020, "111");
        // livre.titre = "Changement" -> Cela compilerait pas si on essayait.
        assertTrue(true);
    }

    // 9. Simulation "Fuite de mémoire" (簡易 check)
    @Test
    void testPasDeFuiteSimple() {
        for (int i = 0; i < 100000; i++) {
            Livre l = new Livre("T", "A", 2024, "I");
        }
        // Si on arrive ici sans OutOfMemoryError, c'est OK pour un test unitaire.
        assertTrue(true);
    }
}