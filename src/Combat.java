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

    // Le combat s'arrête dès qu'un des deux combattants tombe à 0 PV
    public static boolean combatTermine(int pvJoueur, int pvEnnemi) {
        return !Personnage.estVivant(pvJoueur) || !Personnage.estVivant(pvEnnemi);
    }
}
