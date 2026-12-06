import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("ServiceRH")
class ServiceRHTest {

    private ServiceRH rh;
    private Developpeur ali;

    @BeforeEach
    void setUp() {
        rh = new ServiceRH();
        ali = new Developpeur("D01", "Ali", 2500);
        ali.ajouterLangage("Java");
        ali.ajouterLangage("Kotlin");
    }

    @Test
    @DisplayName("La promotion conserve l'identité et la rémunération liée aux compétences")
    void promouvoirConserveLesDonneesMetier() {
        Employe lead = rh.promouvoir(ali);

        assertEquals("D01", lead.matricule);
        assertEquals("Ali", lead.getNom());
        assertEquals(2500, lead.salaireBase, 0.001);
        assertEquals(2500 + 2 * 150, lead.calculerSalaire(), 0.001);
    }
}
