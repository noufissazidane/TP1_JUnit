import org.example.Livre;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

public class LivreAvanceTest {

    private Livre livre;
    private final LocalDate dateValide = LocalDate.of(2020, 5, 15);

    @BeforeEach
    void setUp() {
        livre = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", dateValide, "9782070612758");
    }

    @Test
    @DisplayName("Test des getters et de la création")
    void testGetters() {
        assertAll("Vérification des champs",
                () -> assertEquals("Le Petit Prince", livre.getTitre()),
                () -> assertEquals("Antoine de Saint-Exupéry", livre.getAuteur()),
                () -> assertEquals(dateValide, livre.getDatePublication()),
                () -> assertEquals("9782070612758", livre.getIsbn())
        );
    }

    @Test
    @DisplayName("Test des setters avec validation")
    void testSetters() {
        livre.setTitre("Nouveau Titre");
        livre.setAuteur("Nouvel Auteur");
        livre.setIsbn("000000");
        // CORRECTION ICI : le nom doit correspondre à la classe Livre
        livre.setDatePublication(LocalDate.of(2024, 1, 1));

        assertEquals("Nouveau Titre", livre.getTitre());
        assertEquals("Nouvel Auteur", livre.getAuteur());
        assertEquals("000000", livre.getIsbn());
        assertEquals(2024, livre.getDatePublication().getYear());
    }

    @Test
    @DisplayName("Test de validation des dates (Limites et Erreurs)")
    void testValidationDate() {
        // Test date nulle
        assertThrows(IllegalArgumentException.class, () -> new Livre("T", "A", null, "I"));

        // Test date trop ancienne (avant l'an 1000)
        assertThrows(IllegalArgumentException.class, () -> new Livre("T", "A", LocalDate.of(999, 12, 31), "I"));

        // Test date dans le futur
        LocalDate futur = LocalDate.now().plusYears(1);
        assertThrows(IllegalArgumentException.class, () -> livre.setDatePublication(futur));
    }

    @Test
    @DisplayName("Couverture totale de la méthode Equals")
    void testEqualsComplet() {
        Livre livreBase = new Livre("Titre", "Auteur", LocalDate.of(2020, 1, 1), "ISBN");

        // 1. Branche : this == o (Même instance)
        assertEquals(livreBase, livreBase);

        // 2. Branche : o == null
        assertNotEquals(null, livreBase);

        // 3. Branche : getClass() != o.getClass() (Autre type d'objet)
        assertNotEquals("Je suis une String", livreBase);

        // 4. Branche : Objets identiques mais instances différentes
        Livre livreIdentique = new Livre("Titre", "Auteur", LocalDate.of(2020, 1, 1), "ISBN");
        assertEquals(livreBase, livreIdentique);

        // 5. Branches : Différences sur chaque attribut (pour couvrir les &&)
        assertNotEquals(livreBase, new Livre("Diff", "Auteur", LocalDate.of(2020, 1, 1), "ISBN"));
        assertNotEquals(livreBase, new Livre("Titre", "Diff", LocalDate.of(2020, 1, 1), "ISBN"));
        assertNotEquals(livreBase, new Livre("Titre", "Auteur", LocalDate.of(2021, 1, 1), "ISBN"));
        assertNotEquals(livreBase, new Livre("Titre", "Auteur", LocalDate.of(2020, 1, 1), "Diff"));
    }
}