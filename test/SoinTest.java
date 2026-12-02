import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SoinTest {

    @Test
    void soinOrdinaireAjouteLesPv() {
        assertEquals(80, Inventaire.pvApresSoin(50, 30, 100));
    }

    @Test
    void soinPresDuMaximumEstPlafonne() {
        assertEquals(100, Inventaire.pvApresSoin(95, 30, 100));
    }

    @Test
    void soinQuandPvDejaAuMaximum() {
        assertEquals(100, Inventaire.pvApresSoin(100, 10, 100));
    }

    @Test
    void soinQuiAtteintPileLeMaximum() {
        assertEquals(100, Inventaire.pvApresSoin(70, 30, 100));
    }

    @Test
    void soinUtileSiPvSousLeMaximum() {
        assertTrue(Inventaire.soinUtile(99, 100));
    }

    @Test
    void soinInutileSiPvAuMaximum() {
        assertFalse(Inventaire.soinUtile(100, 100));
    }

    @Test
    void soinNegatifEstRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Inventaire.pvApresSoin(50, -10, 100));
    }

    @Test
    void pvNegatifsSontRefusesPourUnSoin() {
        assertThrows(IllegalArgumentException.class, () -> Inventaire.pvApresSoin(-5, 10, 100));
    }
}
