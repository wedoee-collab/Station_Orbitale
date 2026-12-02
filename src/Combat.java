public class Combat {

    // Règle de dégâts : la cible perd exactement les dégâts de l'attaquant, sans descendre sous 0
    public static int pvApresAttaque(int pv, int degats) {
        if (pv < 0) {
            throw new IllegalArgumentException("PV négatifs interdits");
        }
        if (degats < 0) {
            throw new IllegalArgumentException("Dégâts négatifs interdits");
        }
        int resultat = pv - degats;
        if (resultat < 0) {
            resultat = 0;
        }
        return resultat;
    }

    // L'attaque totale est l'attaque de base plus le bonus de chaque arme possédée
    public static int attaqueTotale(int attaqueBase, int[] bonusArmes, boolean[] armesPossedees) {
        if (attaqueBase < 0) {
            throw new IllegalArgumentException("Attaque négative interdite");
        }
        int total = attaqueBase;
        for (int i = 0; i < bonusArmes.length; i++) {
            if (armesPossedees[i]) {
                total = total + bonusArmes[i];
            }
        }
        return total;
    }

    // Le combat s'arrête dès qu'un des deux combattants tombe à 0 PV
    public static boolean combatTermine(int pvJoueur, int pvEnnemi) {
        return !Personnage.estVivant(pvJoueur) || !Personnage.estVivant(pvEnnemi);
    }
}
