import org.example.Livre;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.time.Year;

public class LivreAvanceTest {

    private final int ANNEE_ACTUELLE = Year.now().getValue();

    // 3 & 7. Test de validation des dates (Valide vs Invalide)
    @Test
    void testDatePublicationValide() {
        // Cas normal
        assertDoesNotThrow(() -> {
            new Livre("Titre", "Auteur", LocalDate.of(2020, 1, 1), "ISBN");
        });
    }

    @Test
    void testDatePublicationInvalideTropAncienne() {
        // Question 7 : Vérifier que l'exception est bien levée
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Livre("Titre", "Auteur", LocalDate.of(999, 12, 31), "ISBN");
        });
        assertTrue(exception.getMessage().contains("entre l'an 1000"));
    }

    @Test
    void testDatePublicationInvalideFutur() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Livre("Titre", "Auteur", LocalDate.of(ANNEE_ACTUELLE + 1, 1, 1), "ISBN");
        });
    }

    // 8. Cas Limites (Début et fin de plage)
    @Test
    void testCasLimitesDates() {
        // Limite basse : an 1000
        assertDoesNotThrow(() -> new Livre("Vieux", "Auteur", LocalDate.of(1000, 1, 1), "1"));

        // Limite haute : Année actuelle
        assertDoesNotThrow(() -> new Livre("Recent", "Auteur", LocalDate.of(ANNEE_ACTUELLE, 1, 1), "2"));
    }

    // 5. Performance avec LocalDate
    @Test
    void testPerformanceLocalDate() {
        assertTimeout(java.time.Duration.ofMillis(500), () -> {
            for (int i = 0; i < 10000; i++) {
                new Livre("T" + i, "A", LocalDate.of(2000, 1, 1), "I");
            }
        });
    }
}
