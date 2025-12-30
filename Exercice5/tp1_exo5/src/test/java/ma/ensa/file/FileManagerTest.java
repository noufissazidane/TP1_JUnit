package ma.ensa.file;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileManagerTest {

    // Crée un dossier temporaire virtuel pour le test
    @TempDir
    Path tempDir;

    @Test
    void testReadFile_ExistingFile() throws IOException {
        // --- Scénario 1 : Lecture d'un fichier existant  ---

        // 1. Préparation : On crée un vrai fichier "test.txt" dans le dossier temporaire
        Path file = tempDir.resolve("test.txt");
        String content = "Contenu de test pour l'exercice 5";
        Files.writeString(file, content);

        // 2. Exécution : On appelle notre classe
        FileManager fileManager = new FileManager();
        String result = fileManager.readFile(file.toString());

        // 3. Vérification : Le contenu lu doit être identique à ce qu'on a écrit
        assertEquals(content, result, "Le contenu lu doit correspondre au fichier écrit");
    }

    @Test
    void testReadFile_FileNotFound() {
        // --- Scénario 2 : Gestion d'exception fichier inexistant  ---

        FileManager fileManager = new FileManager();
        String invalidPath = "chemin/qui/nexiste/pas/fichier_fantome.txt";

        // On vérifie que la méthode "lève une exception appropriée" [cite: 152]
        Exception exception = assertThrows(IOException.class, () -> {
            fileManager.readFile(invalidPath);
        });

        // On peut même vérifier le message pour être précis
        assertTrue(exception.getMessage().contains("n'existe pas"));
    }
}