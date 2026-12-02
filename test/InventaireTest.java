import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InventaireTest {

    @Test
    void objetDisponibleSiStockPositif() {
        assertTrue(Inventaire.estDisponible(2));
    }

    @Test
    void objetIndisponibleSiStockVide() {
        assertFalse(Inventaire.estDisponible(0));
    }

    @Test
    void retraitAutoriseDiminueLeStock() {
        assertEquals(1, Inventaire.retirer(2, 1));
    }

    @Test
    void retraitEgalAuStockVideLeStock() {
        assertEquals(0, Inventaire.retirer(2, 2));
    }

    @Test
    void retraitSuperieurAuStockEstRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Inventaire.retirer(1, 2));
    }

    @Test
    void retraitDansStockVideEstRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Inventaire.retirer(0, 1));
    }

    @Test
    void ajoutAugmenteLeStock() {
        assertEquals(3, Inventaire.ajouter(2, 1));
    }

    @Test
    void ajoutDansStockVide() {
        assertEquals(1, Inventaire.ajouter(0, 1));
    }

    @Test
    void ajoutNegatifEstRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Inventaire.ajouter(2, -1));
    }

    @Test
    void retraitNegatifEstRefuse() {
        assertThrows(IllegalArgumentException.class, () -> Inventaire.retirer(2, -1));
    }
}
