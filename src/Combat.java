public class Combat {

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

    public static boolean combatTermine(int pvJoueur, int pvEnnemi) {
        return !Personnage.estVivant(pvJoueur) || !Personnage.estVivant(pvEnnemi);
    }
}
