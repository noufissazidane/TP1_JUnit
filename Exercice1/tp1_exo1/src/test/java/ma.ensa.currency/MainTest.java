package ma.ensa.currency;


import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void testMainInteraction() {
        // On prépare le texte "100" suivi d'un retour à la ligne
        // C'est comme si l'utilisateur tapait 100 et faisait Entrée.
        String input = "100\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // On détourne la sortie console pour pouvoir lire ce que le programme affiche
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // On appelle la méthode main comme n'importe quelle autre méthode
        Main.main(new String[]{});

        // On vérifie que le programme a bien affiché le résultat attendu
        // 100 MAD * 0.09 = 9.00 EUR
        String sortieEcran = outContent.toString();

        // On vérifie que la sortie contient bien "9,00 EUR" ou "9.00 EUR" (selon la langue du PC)
        assertTrue(sortieEcran.contains("9,00") || sortieEcran.contains("9.00"),
                "Le programme aurait dû afficher 9.00 EUR");
    }

    @Test
    void testMainInvalidInput() {
        // --- Scénario alternatif : L'utilisateur tape du texte au lieu d'un nombre ---
        String input = "blabla\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        Main.main(new String[]{});

        assertTrue(outContent.toString().contains("Saisie invalide"),
                "Le programme aurait dû détecter une saisie invalide");
    }
}
