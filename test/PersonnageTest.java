import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonnageTest {

    @Test
    void herosAvecDesPvEstVivant() {
        assertTrue(Personnage.estVivant(100));
    }

    @Test
    void herosAUnPvEstEncoreVivant() {
        assertTrue(Personnage.estVivant(1));
    }

    @Test
    void herosAExactementZeroPvEstMort() {
        assertFalse(Personnage.estVivant(0));
    }
}
