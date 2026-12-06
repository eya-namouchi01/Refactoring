import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Manager")
class ManagerTest {

    private Employe manager;
    private final ByteArrayOutputStream sortie = new ByteArrayOutputStream();
    private PrintStream sortieOriginale;

    @BeforeEach
    void setUp() {
        manager = new Employe("M01", "Sarra", 3000);
        manager.ajouterRoleManager();
        sortieOriginale = System.out;
        System.setOut(new PrintStream(sortie));
    }

    @AfterEach
    void tearDown() {
        System.setOut(sortieOriginale);
    }

    @Test
    @DisplayName("Sans équipe, le salaire est égal au salaire de base")
    void salaireSansEquipe() {
        assertEquals(3000, manager.calculerSalaire(), 0.001);
    }

    @Test
    @DisplayName("Chaque membre de l'équipe ajoute une prime de 200")
    void salaireAvecEquipe() {
        manager.ajouterMembre(new Employe("E01", "Amine", 2000));
        manager.ajouterMembre(new Employe("D01", "Ali", 2500));

        assertEquals(3000 + 2 * 200, manager.calculerSalaire(), 0.001);
    }

    @Test
    @DisplayName("evaluer affiche le nom du manager et de l'employé évalué")
    void evaluerAfficheMessage() {
        manager.evaluer(new Employe("E01", "Amine", 2000));

        assertEquals("Sarra évalue Amine", sortie.toString().trim());
    }
}
