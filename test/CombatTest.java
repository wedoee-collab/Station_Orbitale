import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CombatTest {

    @Test
    void attaqueOrdinaireRetireLesDegats() {
        assertEquals(85, Combat.pvApresAttaque(100, 15));
    }

    @Test
    void attaqueQuiRameneExactementAZero() {
        assertEquals(0, Combat.pvApresAttaque(30, 30));
    }

    @Test
    void attaqueTropForteNeDescendPasSousZero() {
        assertEquals(0, Combat.pvApresAttaque(10, 16));
    }

    @Test
    void attaqueSansDegatsNeChangeRien() {
        assertEquals(50, Combat.pvApresAttaque(50, 0));
    }

    @Test
    void degatsNegatifsSontRefuses() {
        assertThrows(IllegalArgumentException.class, () -> Combat.pvApresAttaque(50, -5));
    }

    @Test
    void pvNegatifsSontRefusesPourUneAttaque() {
        assertThrows(IllegalArgumentException.class, () -> Combat.pvApresAttaque(-1, 10));
    }

    @Test
    void combatContinueSiLesDeuxSontVivants() {
        assertFalse(Combat.combatTermine(50, 30));
    }

    @Test
    void combatTermineSiEnnemiAZero() {
        assertTrue(Combat.combatTermine(50, 0));
    }

    @Test
    void combatTermineSiJoueurAZero() {
        assertTrue(Combat.combatTermine(0, 30));
    }
}
