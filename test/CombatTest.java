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
    void attaqueSansArmeVautAttaqueDeBase() {
        assertEquals(15, Combat.attaqueTotale(15, new int[]{5, 15}, new boolean[]{false, false}));
    }

    @Test
    void attaqueAvecCouteauSeulement() {
        assertEquals(20, Combat.attaqueTotale(15, new int[]{5, 15}, new boolean[]{true, false}));
    }

    @Test
    void attaqueAvecAk47Seulement() {
        assertEquals(30, Combat.attaqueTotale(15, new int[]{5, 15}, new boolean[]{false, true}));
    }

    @Test
    void attaqueAvecLesDeuxArmesCumuleLesBonus() {
        assertEquals(35, Combat.attaqueTotale(15, new int[]{5, 15}, new boolean[]{true, true}));
    }

    @Test
    void attaqueDeBaseNegativeEstRefusee() {
        assertThrows(IllegalArgumentException.class, () -> Combat.attaqueTotale(-1, new int[]{5, 15}, new boolean[]{false, false}));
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
