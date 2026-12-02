public class Personnage {

    // Un personnage à exactement 0 PV est considéré comme mort
    public static boolean estVivant(int pv) {
        return pv > 0;
    }
}
