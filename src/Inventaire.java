public class Inventaire {

    public static boolean estDisponible(int quantite) {
        return quantite > 0;
    }

    // Refuse tout retrait qui rendrait le stock négatif
    public static int retirer(int quantite, int nombre) {
        if (nombre < 0) {
            throw new IllegalArgumentException("Impossible de retirer une quantité négative");
        }
        if (nombre > quantite) {
            throw new IllegalArgumentException("Stock insuffisant");
        }
        return quantite - nombre;
    }

    public static int ajouter(int quantite, int nombre) {
        if (nombre < 0) {
            throw new IllegalArgumentException("Impossible d'ajouter une quantité négative");
        }
        return quantite + nombre;
    }

    public static boolean soinUtile(int pv, int pvMax) {
        return pv < pvMax;
    }

    // Le soin ne peut jamais faire dépasser le maximum de PV
    public static int pvApresSoin(int pv, int soin, int pvMax) {
        if (pv < 0) {
            throw new IllegalArgumentException("PV négatifs interdits");
        }
        if (soin < 0) {
            throw new IllegalArgumentException("Soin négatif interdit");
        }
        int resultat = pv + soin;
        if (resultat > pvMax) {
            resultat = pvMax;
        }
        return resultat;
    }
}
