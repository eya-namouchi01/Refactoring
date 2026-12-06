import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Developpeur")
class DeveloppeurTest {

    private Employe dev;
    private final ByteArrayOutputStream sortie = new ByteArrayOutputStream();
    private PrintStream sortieOriginale;

    @BeforeEach
    void setUp() {
        dev = new Employe("D01", "Ali", 2500);
        dev.ajouterRoleDeveloppeur();
        sortieOriginale = System.out;
        System.setOut(new PrintStream(sortie));
    }

    @AfterEach
    void tearDown() {
        System.setOut(sortieOriginale);
    }

    @Test
    @DisplayName("Sans langage, le salaire est égal au salaire de base")
    void salaireSansLangage() {
        assertEquals(2500, dev.calculerSalaire(), 0.001);
    }

    @Test
    @DisplayName("Chaque langage ajoute une prime de 150")
    void salaireAvecLangages() {
        dev.ajouterLangage("Java");
        dev.ajouterLangage("Kotlin");

        assertEquals(2500 + 2 * 150, dev.calculerSalaire(), 0.001);
    }

    @Test
    @DisplayName("revoirCode affiche le nom du développeur et la PR")
    void revoirCodeAfficheMessage() {
        dev.revoirCode("#42");

        assertEquals("Ali relit la PR #42", sortie.toString().trim());
    }
}
