import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Employe")
class EmployeTest {

    private Employe employe;

    @BeforeEach
    void setUp() {
        employe = new Employe("E01", "Amine", 2000);
    }

    @Test
    @DisplayName("getNom retourne le nom de l'employé")
    void getNomRetourneLeNom() {
        assertEquals("Amine", employe.getNom());
    }

    @Test
    @DisplayName("getMatricule retourne le matricule de l'employé")
    void getMatriculeRetourneLeMatricule() {
        assertEquals("E01", employe.getMatricule());
    }

    @Test
    @DisplayName("Le salaire d'un employé simple est égal au salaire de base")
    void salaireEgalSalaireBase() {
        assertEquals(2000, employe.calculerSalaire(), 0.001);
    }
}
