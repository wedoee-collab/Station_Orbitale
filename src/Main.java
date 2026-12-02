import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static String nom;
    static int pvMax = 100;
    static int pv = 100;
    // Le héros tue chaque ennemi en un nombre exact de coups (15 divise 30, 60 et 90)
    static int attaque = 15;

    // Un lieu par ennemi, dans l'ordre : sans soin, le héros arrive à 50 PV face à ARGOS et perd
    static String[] nomsLieux = {"Dortoir", "Laboratoire", "Salle des machines"};
    static String[] nomsEnnemis = {"Robot de ménage", "Créature du labo", "ARGOS"};
    static int[] pvEnnemis = {30, 60, 90};
    static int[] attaquesEnnemis = {8, 14, 16};
    static String[] phrasesEnnemis = {
        "\"Surface sale détectée. Nettoyage en cours.\"",
        "\"GRAAAOU !\" (traduction : je vais te bouffer.)",
        "\"Je vais t'éclater.\""
    };

    static int lieuActuel = 0;

    // Un même indice désigne le même objet dans les trois tableaux
    static String[] nomsObjets = {"Kit de soin", "Barre protéinée périmée"};
    static int[] quantitesObjets = {2, 2};
    static int[] soinsObjets = {30, 10};

    public static void afficherIntroduction() {
        System.out.println();
        System.out.println("BIP. BIP. BIIIIP.");
        System.out.println("Tu ouvres un oeil. Puis le deuxième...");
        System.out.println();
        System.out.println("Bienvenue à bord de la station, " + nom + ".");
        System.out.println("Petit souci : tout le monde est mort.");
        System.out.println("Et l'ordinateur de bord, ARGOS, a décidé qu'il était désormais le capitaine.");
        System.out.println();
        System.out.println("ARGOS : \"Bonjour " + nom + ". Merci de rester calme pendant votre élimination.\"");
        System.out.println();
        System.out.println("Ta mission : atteindre la capsule de secours avant de finir en morceaux.");
    }

    public static void afficherMenu() {
        System.out.println();
        System.out.println("Qu'est-ce que tu fous ?");
        System.out.println("1 - Vérifier que tu es encore en un seul morceau");
        System.out.println("2 - Avancer vers : " + nomsLieux[lieuActuel]);
        System.out.println("3 - Fouiller ton sac");
        System.out.println("0 - Retourner te cacher comme une merde");
    }

    public static void afficherEtat() {
        System.out.println();
        System.out.println("Diagnostic de " + nom);
        System.out.println("PV : " + pv + "/" + pvMax);
        System.out.println("Attaque : " + attaque);
        System.out.println("Prochain lieu : " + nomsLieux[lieuActuel]);
        System.out.println("Moral : étonnamment bon pour un joueur de WOW");
    }

    public static void afficherInventaire() {
        System.out.println();
        System.out.println("Contenu du sac :");
        for (int i = 0; i < nomsObjets.length; i++) {
            System.out.println((i + 1) + " - " + nomsObjets[i] + " x" + quantitesObjets[i] + " (soigne " + soinsObjets[i] + " PV)");
        }
    }

    // Renvoie true seulement si un objet a vraiment été consommé, pour savoir si l'ennemi riposte
    public static boolean utiliserObjet() {
        afficherInventaire();
        System.out.println("0 - Refermer le sac");
        System.out.print("Quel objet ? ");
        String choix = scanner.nextLine();

        if (choix.equals("0")) {
            System.out.println("Tu refermes ton sac.");
            return false;
        }

        int numero = -1;
        for (int i = 0; i < nomsObjets.length; i++) {
            if (choix.equals("" + (i + 1))) {
                numero = i;
            }
        }

        if (numero == -1) {
            System.out.println("Cet objet n'existe pas, même dans tes rêves.");
            return false;
        }

        if (!Inventaire.estDisponible(quantitesObjets[numero])) {
            System.out.println("Plus aucun " + nomsObjets[numero] + ". Tu fouilles le fond du sac pour rien.");
            return false;
        }

        if (!Inventaire.soinUtile(pv, pvMax)) {
            System.out.println("Tu es déjà en pleine forme. Garde ça pour plus tard.");
            return false;
        }

        int ancienPv = pv;
        pv = Inventaire.pvApresSoin(pv, soinsObjets[numero], pvMax);
        quantitesObjets[numero] = Inventaire.retirer(quantitesObjets[numero], 1);
        System.out.println("Tu utilises : " + nomsObjets[numero] + ". +" + (pv - ancienPv) + " PV (" + pv + "/" + pvMax + ").");
        System.out.println("Il en reste " + quantitesObjets[numero] + ".");
        return true;
    }

    public static String demanderChoix(String option1, String option2) {
        String choix;
        boolean valide;
        do {
            System.out.println("1 - " + option1);
            System.out.println("2 - " + option2);
            System.out.print("Ton choix : ");
            choix = scanner.nextLine();
            valide = choix.equals("1") || choix.equals("2");
            if (!valide) {
                System.out.println("ARGOS : \"Ce n'était pas une des options. Réessaie, humain.\"");
            }
        } while (!valide);
        return choix;
    }

    public static void gagnerObjet(int numero) {
        quantitesObjets[numero] = Inventaire.ajouter(quantitesObjets[numero], 1);
        System.out.println("Tu gagnes : " + nomsObjets[numero] + ". Tu en as maintenant " + quantitesObjets[numero] + ".");
    }

    public static void perdrePv(int degats) {
        pv = Combat.pvApresAttaque(pv, degats);
        System.out.println("Tu perds " + degats + " PV. Il te reste " + pv + " PV.");
    }

    public static void sceneDortoir() {
        System.out.println();
        System.out.println("-- DORTOIR --");
        System.out.println("Des lits défaits, des chaussettes qui flottent, une odeur de mort. Normal.");
        System.out.println("Une rangée de casiers est entrouverte. Au fond, un bruit d'aspirateur approche.");
        String choix = demanderChoix("Fouiller les casiers", "Filer vers la porte");
        if (choix.equals("1")) {
            System.out.println("Entre deux slips sales, tu trouves quelque chose de comestible. Enfin, presque.");
            gagnerObjet(1);
        } else {
            System.out.println("Tu files sans rien toucher. Prudent, mais les mains vides.");
        }
    }

    public static void sceneLaboratoire() {
        System.out.println();
        System.out.println("-- LABORATOIRE --");
        System.out.println("Des éprouvettes brisées partout. Une cage géante, ouverte. Vide. Super.");
        System.out.println("Une armoire à pharmacie est accrochée au mur, de l'autre côté de la salle.");
        String choix = demanderChoix("Forcer l'armoire à pharmacie", "Traverser sur la pointe des pieds");
        if (choix.equals("1")) {
            System.out.println("CRAC ! L'armoire cède... et le bruit réveille quelque chose.");
            gagnerObjet(0);
            System.out.println("Une masse poilue te tombe dessus par surprise !");
            perdrePv(attaquesEnnemis[1]);
        } else {
            System.out.println("Tu avances sans un bruit. Pas assez discret quand même.");
        }
    }

    public static void sceneSalleDesMachines() {
        System.out.println();
        System.out.println("-- SALLE DES MACHINES --");
        System.out.println("La capsule de secours est juste derrière. Entre elle et toi : le coeur d'ARGOS.");
        System.out.println("Un gros câble alimente ses circuits. Il grésille méchamment.");
        String choix = demanderChoix("Arracher le câble à mains nues", "Affronter ARGOS à pleine puissance");
        if (choix.equals("1")) {
            System.out.println("BZZZT ! Tu prends une sacrée décharge, mais ARGOS perd une partie de son énergie.");
            perdrePv(20);
            pvEnnemis[2] = Combat.pvApresAttaque(pvEnnemis[2], 30);
        } else {
            System.out.println("ARGOS : \"Courageux. Et stupide. Surtout stupide.\"");
        }
    }

    public static boolean avancer() {
        if (lieuActuel == 0) {
            sceneDortoir();
        } else if (lieuActuel == 1) {
            sceneLaboratoire();
        } else {
            sceneSalleDesMachines();
        }

        if (!Personnage.estVivant(pv)) {
            System.out.println("Tu t'effondres avant même le combat. Pas ta journée.");
            return false;
        }
        return combattre(lieuActuel);
    }

    public static boolean combattre(int numero) {
        String ennemi = nomsEnnemis[numero];
        int pvEnnemi = pvEnnemis[numero];
        int attaqueEnnemi = attaquesEnnemis[numero];

        System.out.println();
        System.out.println("Attention ! " + ennemi + " te barre la route ! (" + pvEnnemi + " PV)");
        System.out.println(ennemi + " : " + phrasesEnnemis[numero]);

        while (!Combat.combatTermine(pv, pvEnnemi)) {
            System.out.println();
            System.out.println(nom + " : " + pv + " PV | " + ennemi + " : " + pvEnnemi + " PV");
            System.out.println("1 - Taper de toutes tes forces");
            System.out.println("2 - Fouiller ton sac");
            System.out.print("Ton choix : ");
            String choix = scanner.nextLine();

            boolean aAgi = false;
            if (choix.equals("1")) {
                pvEnnemi = Combat.pvApresAttaque(pvEnnemi, attaque);
                System.out.println("Tu infliges " + attaque + " dégâts. " + ennemi + " : " + pvEnnemi + " PV.");
                aAgi = true;
            } else if (choix.equals("2")) {
                aAgi = utiliserObjet();
            } else {
                System.out.println("Tu hésites... L'ennemi te regarde bizarrement. Choisis une vraie action stp.");
            }

            // Un ennemi vaincu ne riposte pas, et une action annulée ne coûte pas de tour
            if (aAgi && Personnage.estVivant(pvEnnemi)) {
                pv = Combat.pvApresAttaque(pv, attaqueEnnemi);
                System.out.println(ennemi + " riposte et t'inflige " + attaqueEnnemi + " dégâts. Il te reste " + pv + " PV.");
            }
        }

        if (Personnage.estVivant(pv)) {
            System.out.println(ennemi + " est dead ! (t'es trop heureux).");
            return true;
        } else {
            System.out.println(ennemi + " t'a eu (MDR). Tu t'effondres sur le sol froid de la station...");
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println("-- STATION ORBITALE --");
        do {
            System.out.print("Ton nom, et vite là ? ");
            nom = scanner.nextLine().trim();
            if (nom.isEmpty()) {
                System.out.println("ARGOS : \"Même les cadavres ont un nom. Réessaie.\"");
            }
        } while (nom.isEmpty());

        afficherIntroduction();

        boolean enJeu = true;
        do {
            afficherMenu();
            System.out.print("Ton choix : ");
            String choix = scanner.nextLine();

            switch (choix) {
                case "1":
                    afficherEtat();
                    break;
                case "2":
                    boolean gagne = avancer();
                    if (!gagne) {
                        System.out.println("*** GAME OVER ***");
                        enJeu = false;
                    } else {
                        lieuActuel++;
                        if (lieuActuel == nomsLieux.length) {
                            System.out.println();
                            System.out.println("Tu sautes dans la capsule. Les moteurs rugissent, la station rétrécit derrière toi.");
                            System.out.println("*** T'as tout bz ! Tu es sauvé, " + nom + ". ***");
                            enJeu = false;
                        }
                    }
                    break;
                case "3":
                    utiliserObjet();
                    break;
                case "0":
                    System.out.println("ARGOS te souhaite une bonne nuit, pour toujours.");
                    enJeu = false;
                    break;
                default:
                    System.out.println("ARGOS : \"Commande non reconnue. Même moi je ne comprends pas.\"");
            }
        } while (enJeu);

        scanner.close();
    }
}
