import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("TechLead")
class TechLeadTest {

    private Employe lead;
    private final ByteArrayOutputStream sortie = new ByteArrayOutputStream();
    private PrintStream sortieOriginale;

    @BeforeEach
    void setUp() {
        lead = new Employe("T01", "Ali", 2800);
        lead.ajouterRoleDeveloppeur();
        lead.ajouterRoleManager();
        sortieOriginale = System.out;
        System.setOut(new PrintStream(sortie));
    }

    @AfterEach
    void tearDown() {
        System.setOut(sortieOriginale);
    }

    // ---------- Comportement attendu ----------

    @Test
    @DisplayName("Sans langage ni équipe, le salaire est égal au salaire de base")
    void salaireDeBase() {
        assertEquals(2800, lead.calculerSalaire(), 0.001);
    }

    @Test
    @DisplayName("Le salaire cumule la prime développeur et la prime manager")
    void salaireCumuleLesDeuxPrimes() {
        lead.ajouterLangage("Java");
        lead.ajouterMembre(new Employe("D02", "Lina", 2200));
        lead.ajouterMembre(new Employe("D03", "Omar", 2200));

        assertEquals(2800 + 1 * 150 + 2 * 200, lead.calculerSalaire(), 0.001);
    }

    @Test
    @DisplayName("Le rôle développeur permet de relire du code")
    void revoirCode() {
        lead.revoirCode("#7");

        assertEquals("Ali relit la PR #7", sortie.toString().trim());
    }

    @Test
    @DisplayName("Un tech lead peut évaluer un membre de son équipe")
    void evaluer() {
        lead.evaluer(new Employe("D02", "Lina", 2200));

        assertEquals("Ali évalue Lina", sortie.toString().trim());
    }
}
