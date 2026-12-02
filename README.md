# Station Orbitale

RPG narratif en console, thème science-fiction.

Tu te réveilles seul à bord d'une station spatiale en panne. L'équipage a disparu et l'ordinateur de bord, ARGOS, s'est proclamé capitaine. Il a décidé de t'éliminer. Ton objectif : traverser la station et atteindre la capsule de secours.

L'aventure passe par trois lieux : le dortoir, le laboratoire et la salle des machines. Chaque lieu propose un choix (fouiller, forcer une armoire, saboter ARGOS...) qui a un effet sur tes objets ou tes points de vie, puis un combat. La partie est gagnée en atteignant la capsule et perdue si le héros tombe à 0 PV.

## Auteur

Nicolas, projet réalisé seul : code du jeu, tests JUnit, débogage et README.

## Environnement

- JDK 17 ou 21
- VS Code
- JUnit 5 (jar fourni dans `lib/`, aucun Maven nécessaire)

## Lancer le jeu

Depuis la racine du projet :

```
javac -d out src/*.java
java -cp out Main
```

## Lancer les tests

Depuis la racine du projet :

```
javac -d out -cp lib/junit-platform-console-standalone-1.11.4.jar src/*.java test/*.java
java -jar lib/junit-platform-console-standalone-1.11.4.jar execute -cp out --scan-classpath
```

Dans VS Code, il suffit d'ajouter `lib/junit-platform-console-standalone-1.11.4.jar` aux bibliothèques référencées du projet, puis de lancer les tests depuis l'onglet Testing.

## Organisation du code

| Fichier | Rôle |
|---|---|
| `src/Main.java` | Menu, scènes de l'aventure, boucle de combat, affichage |
| `src/Combat.java` | Calcul de l'attaque avec les armes, des PV après une attaque, détection de fin de combat |
| `src/Inventaire.java` | Disponibilité d'un objet, ajout et retrait du stock, PV après soin |
| `src/Personnage.java` | Détection de la mort du personnage |
| `test/` | Tests JUnit 5 des règles du jeu |

Les règles de calcul sont séparées de `Scanner` et `System.out.println` pour pouvoir être testées.

## Règles du jeu

- Le héros commence avec 100 PV (maximum 100) et 15 d'attaque.
- Le couteau (+5) est trouvé au début de l'aventure. L'AK-47 (+15) n'est trouvé que si le joueur force l'armoire du laboratoire. Les bonus s'ajoutent à l'attaque de base et se cumulent.
- Une attaque retire exactement les dégâts de l'attaquant. Les PV ne descendent jamais sous 0.
- Un personnage à 0 PV est mort et ne riposte plus. Le combat s'arrête dès qu'un des deux tombe à 0.
- Le kit de soin rend 30 PV, la barre protéinée 10 PV, sans jamais dépasser le maximum. Un objet n'est pas consommé si les PV sont déjà au maximum.
- Un objet absent du stock ne peut pas être utilisé. Les quantités ne deviennent jamais négatives.
- Les valeurs invalides (dégâts, soins, PV ou quantités négatifs) lèvent une `IllegalArgumentException`.

| Ennemi | Lieu | PV | Attaque |
|---|---|---|---|
| Robot de ménage | Dortoir | 30 | 8 |
| Créature du labo | Laboratoire | 60 | 14 |
| ARGOS | Salle des machines | 90 | 16 |

Sans soin et sans AK-47, le héros arrive face à ARGOS avec 64 PV et ARGOS le ramène pile à 0 : il faut se soigner ou trouver l'AK-47 pour gagner.

## Fonctionnalités réalisées

- Saisie du nom, introduction, menu en boucle (état, avancer, sac, quitter)
- Combat au tour par tour contre trois ennemis différents
- Inventaire de deux objets stockés dans des tableaux, utilisable dans le menu et en combat
- Aventure en trois lieux avec un choix à conséquence dans chaque lieu
- Fin de victoire et fin de défaite
- Saisies invalides gérées partout sans planter le jeu
- 35 tests JUnit sur le combat, les armes, le soin, l'inventaire et l'état du personnage (cas nominaux, limites et invalides)

Bonus : deux armes qui augmentent l'attaque (couteau trouvé au réveil, AK-47 caché dans l'armoire du laboratoire).

## Couverture des tests

Les tests couvrent toutes les règles de calcul :

- `Combat` : attaque ordinaire, attaque sans dégâts, attaque qui ramène pile à 0, attaque plus forte que les PV restants, valeurs négatives refusées, fin de combat quand l'un ou l'autre tombe à 0, attaque sans arme, avec une seule arme ou avec les deux.
- `Inventaire` : stock disponible ou vide, ajout, retrait normal, retrait égal au stock, retrait supérieur au stock, quantités négatives refusées.
- Soin : soin ordinaire, soin plafonné près du maximum, soin qui tombe pile sur le maximum, soin inutile à PV max, valeurs négatives refusées.
- `Personnage` : vivant, vivant à 1 PV, mort à exactement 0 PV.

Ce qui reste peu vérifié automatiquement : la classe `Main` (menus, scènes, boucle de combat, saisies du joueur). Elle dépend de `Scanner` et a été vérifiée à la main en jouant une partie gagnée, une partie perdue et des saisies invalides.

## Bug rencontré et correction

Bug introduit volontairement dans `Combat.pvApresAttaque` : la condition `if (resultat < 0)` a été remplacée par `if (resultat < -10)`.

1. Le test `attaqueTropForteNeDescendPasSousZero` échoue : `expected: <0> but was: <-6>`. Un héros à 10 PV qui prend 16 dégâts se retrouve à -6 PV.
2. Point d'arrêt sur la ligne `if (resultat < ...)`, puis test relancé en mode debug. L'inspection des variables montre `pv = 10`, `degats = 16`, `resultat = -6`.
3. En pas à pas, l'exécution saute directement à `return resultat` sans passer par `resultat = 0` : la condition est fausse car -6 n'est pas inférieur à -10. Les PV négatifs entre -1 et -10 ne sont donc jamais ramenés à 0.
4. Correction : retour à `if (resultat < 0)`. Le test concerné repasse, puis toute la suite (30 tests) réussit.
