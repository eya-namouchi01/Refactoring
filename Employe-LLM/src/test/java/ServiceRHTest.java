import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("ServiceRH")
class ServiceRHTest {

    private ServiceRH rh;
    private Employe ali;

    @BeforeEach
    void setUp() {
        rh = new ServiceRH();
        ali = new Employe("D01", "Ali", 2500);
        ali.ajouterRoleDeveloppeur();
        ali.ajouterLangage("Java");
        ali.ajouterLangage("Kotlin");
    }

    @Test
    @DisplayName("La promotion conserve l'identité et la rémunération liée aux compétences")
    void promouvoirConserveLesDonneesMetier() {
        Employe lead = rh.promouvoir(ali);

        assertSame(ali, lead);
        assertEquals("D01", lead.getMatricule());
        assertEquals("Ali", lead.getNom());
        assertEquals(2500 + 2 * 150, lead.calculerSalaire(), 0.001);
        lead.ajouterMembre(new Employe("D02", "Lina", 2200));
        assertEquals(2500 + 2 * 150 + 200, ali.calculerSalaire(), 0.001);
    }

    @Test
    @DisplayName("Seul un employé avec le rôle développeur peut être promu")
    void refuserPromotionSansRoleDeveloppeur() {
        Employe employe = new Employe("E01", "Amine", 2000);

        assertThrows(IllegalArgumentException.class, () -> rh.promouvoir(employe));
    }
}
