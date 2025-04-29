# l2s4-projet-2025

# Equipe

- Louis GOLLIOT
- Zakary NOLLET
- Alex DEPREZ--PONTHIEUX
- Eliot GODIN

# Sujet

[Le sujet 2025](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2025.pdf)

# Information Importante
Pour lancer le jeu, se réferer aux commandes de la section Livrable 4 [ici](#livrable-4)

# Livrables

Les paragraphes concernant les livrables doivent être rempli avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

### Atteinte des objectifs

Pour atteindre les objectifs, plusieurs choix ont dû être effectués. Voici les décisions prises pour le livrable 1 : 

#### Modélisation du plateau

Le plateau est représenté par une classe qui contient un tableau en 2 dimensions composé de cellules. Pour permettre l'accès à toutes les cellules du tableau, nous avons mis en place, à la manière du jeu Othello, un système de position (x,y).

Chaque cellule stocke un bâtiment et un biome, ce dernier étant lié à une ressource que le biome produit. Les biomes et les ressources sont modélisés par des énumérations, car cela nous a semblé être l'approche la plus pertinente au début du projet.

#### Génération de carte

Pour créer une carte de jeu, nous avons développé un générateur de carte qui remplit automatiquement un plateau. L'algorithme de génération suit ces étapes : 

1. Une position aléatoire est choisie sur le bord du plateau pour démarrer.
2. À chaque itération, une position adjacente est sélectionnée aléatoirement pour éviter de gérer des cases isolées.
3. Ce processus continue jusqu'à ce qu'un tiers de la carte soit rempli de terre.
4. Ensuite, toutes les cases vides restantes sont remplies avec de la mer, et le type de biome des tuiles déjà placées est déterminé aléatoirement.

Vous pouvez consulter le [pseudo-code](pseudoCodeAlgoGeneration.txt) de l'algorithme pour plus de détails.

#### Difficultés restantes à résoudre

- Remplacer des énumérations comme Biome et Ressource par une hiérarchie utilisant des sous-classes "atomiques".


#### COMMANDES (obsolètes)
- générer la javadoc : ```make doc```
- nettoyer les .class : ```make clean```
- compilation des classes du livrable1 : ```make```
- création du jar 'livrable1.jar' : ```make jar```
- exécuter le jar : ```java -jar livrable1.jar <board_width> <board_height>```
- compil tests : ```javac -classpath junit-console.jar:classes test/map/*.java```\
```javac -classpath junit-console.jar:classes test/gameUtil/resource/*.java```\
```javac -classpath junit-console.jar:classes test/gameUtil/biome/*.java```\
```javac -classpath junit-console.jar:classes test/util/*.java```
- execute tests : ```java -jar junit-console.jar -classpath test:classes -scan-classpath```




## Livrable 2

### Atteinte des objectifs
Tous les objectifs ont été realisé. Creation de tout les batiment selon une strcuture commmune, creation d'une methode pour les ameliorer . Place les batiment sur la map en fonction de leur differentes contrainte. 

### Difficultés restant à résoudre
Comment quand le joueur a choisit un batiment a construire, l'initialiser, sans utiliser un switch case ou une liste de if mais utiliser un moyen general 

#### COMMANDES 
- générer la javadoc : ```make doc```
- nettoyer les .class : ```make clean```
- compilation des classes du livrable1 : ```make```
- création du jar 'livrable2.jar' : ```make jar```
- exécuter le jar : ```java -jar livrable2.jar <board_width> <board_height>```
- compil et execution des tests : ```` make test```

## Livrable 3

### Atteinte des objectifs
Tous les objectifs ont été realisé. Creation de toutes les actions (sauf celles qui demandent deux joueurs).
Chaque action possèdent un canExecute et un execute héritant de Action, les actions sont éxécutées en fonction de leur conditions.
Creation des chooser dans listchooser
Creation d'une classe pour détecter les îles 

### Difficultés restant à résoudre
Passer une liste d'action pour chaque joueur et proposer seulement celles pouvant être effectuées

#### COMMANDES 
- générer la javadoc : ```make doc```
- nettoyer les .class : ```make clean```
- compilation des classes du livrable3Ares et livrable3Demeter : ```make```
- création des jar 'livrable3Ares.jar' et 'livrable3Demeter.jar' : ```make jar```
- exécuter le jar d'Ares : ```java -jar livrable3Ares.jar <board_width> <board_height>```
- exécuter le jar de Demeter : ```java -jar livrable3Demeter.jar <board_width> <board_height>```
- compil et execution des tests : ``` make test```
- essayer Ares : ``` make tryAres ```
- essayer Ares : ``` make tryDemeter ```

## Livrable 4

### Atteinte des objectifs

### Difficultés restant à résoudre

#### COMMANDES 
- Création des deux .jar : ```make```
- Création de ares.jar : ```make ares.jar```
- Création de demeter.jar :  ```make demeter.jar```
- générer la javadoc : ```make doc```
- nettoyer les .class : ```make clean```
- compil et execution des tests : ``` make test```
- ```make cls```


# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et avant de quitter la salle. 

Pour chaque semaine on y trouvera :
- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## UML

[LucidChart : UML Diagram Rendu final partie 1](https://lucid.app/lucidchart/36c2de95-641b-4f96-a240-348c1bc9b026/edit?view_items=EY8HoqgV.m3v&invitationId=inv_259f2f97-9eee-4309-bf2f-817356e93e57)
[LucidChart : UML Diagram Rendu final partie 2](https://lucid.app/lucidchart/2c6e39c6-91dc-402b-bd05-f60687a0bcb6/edit?viewport_loc=-351%2C-201%2C2333%2C1147%2C0_0&invitationId=inv_3149e9e1-2d53-4e49-ac8c-acca895ea77e)

## Diapo soutenance

[Le diaporama de la soutenance](https://docs.google.com/presentation/d/1l5asj8mvKjhBjGyKmZXf-bnyhDAO__OWwnhbHyZk244/edit?usp=sharing)
## Semaine 1 

### Ce qui a été réalisé
Mise en commun des points de vue sur la conception des jeux et importation de quelques modules déjà réalisés lors de projets précédents (ex: Othello) 

### Difficultés rencontrées
- Approche pour la gestion des tuiles. 
- Type de classe pour la création des Bbâtiments (Enum, Abstract(<-) ou SuperClass(<-))
- Gestion des ressources, biomes, directions (enum)
- Solutions envisagées : voir UML

### Objectifs pour la semaine 2
- (Alex)	Implementation des tuiles
- (Zakary)	Implementation des biomes, ressources
- (Louis)	Implementation des positions, direction
- (Eliot)	Implementation du plateau

## Semaine 2

### Ce qui a été réalisé
Implémentation des classes : Board (+InvalidPositionException), Cell, Biome, Ressource, Position, Direction
Début du code de génération de la map par Alex et Eliot, après discussion de l'algorithmique ensemble.
Création de la superclasse bâtiment et début de la création des classes filles par Louis et Zakary.

### Difficultés rencontrées
- Comment gérer le coût de construction des bâtiments ? -> dans la verification de si on peut poser un batiment lors du jeu 
- Comment récupèrer les ressources pour chaque joueur ? ->  le joueur aura une liste des tuiles sous son contrôle

### Objectifs pour la semaine 3
- (Zakary, Louis)	Implementation des bâtiments pour le jeu demeter
- (Zakary, Louis)	Implementation des bâtiments pour le jeu ares 
- (Alex, Eliot)		Suite et Fin de la génération du plateau (+ premier affichage propre)
- (Everyone)		Implementation la classe abstraite joueur (+ classes filles)
- CLASSES DE TESTS À RÉALISER (BoardTest, CellTest, BiomeTest, RessourceTest, PositionTest, DirectionTest)

## Semaine 3

### Ce qui a été réalisé
Discussion sur comment faire évoluer les bâtiments. On a envisagé plusieurs solution : 
- créer une methode upgrade par classe de bâtiment par jeu potentiel qui modifie le batiment de la cell par le batiment évolué
- faire l'évolution grace a une cell mis en attribut du batiment
- le faire depuis les regles du jeu 
- mettre en place un "évolutioneur"
solution choisie : option 1+3 mais return du batiment évolué et gestion du remplacement dans les règles du jeu
Et aussi code de tests sur la generation et ecriture de documentation.

### Difficultés rencontrées
- diifcultés relations humaines
- COMMUNICATION des intentions 

### Objectifs pour la semaine 4
- faire la documentation
- finir bâtiment
- réfléchir pour la suite : les actions   	

## Semaine 4

### Ce qui a été réalisé
Avance sur le compte rendu du livrable 1, amélioration de la création de la carte, évolution des noms de classe pour les batiments, code de la methode getIsland qui détecte le nombre d'ile et renvoie les tuiles  qui composent une ile , création d'une classe qui va repertorié tous les prix des batiments ,création de la sous classe ConqueringPlayer qui serviras dans ares.

### Difficultés rencontrées
Révision de la vision sur les enums de biomes et resources.
### Objectifs pour la semaine 5
- FAIRE LES DOCS !!!!
- bien faire les packages
- finir de completer la partie livrable 1

## Semaine 5

### Ce qui a été réalisé
Code de la classe de test de tout les buildings, début du main pour le livrable2, réflexion sur les actions ou l'on vérifie la possibilitée de faire une action 

### Difficultés rencontrées

### Objectifs pour la semaine 6
- (Alex)	
- (Zakary)	revoir le code de merge et check iland dans create map comme le prof a dit (attention au break), continuer livrable2 
- (Louis)	code de la classe demeter players et si le time ares aussi 
- (Eliot)	

## Semaine 6

### Ce qui a été réalisé
Merge de branches, longue discussion avec Monsieur Routier sur l'avancer et comment réaliser certaines choses 

### Difficultés rencontrées
aucune 

### Objectifs pour la semaine 7
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	

## Semaine 7

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine 8
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	

## Semaine 8

### Ce qui a été réalisé

Discussion sur l'uml des actions, lecture des ressources sur le listChooser envoyé par Monsieur Varré, correction de fail de test et ajout d'une methode equals dans Entity pour que les hashMap de entityCost
### Difficultés rencontrées
Equals, verifier que c'est bien une meme instance de sous-classe dans sentity mais règle par le fait de récupérer le nom de la classe;

### Objectifs pour la semaine 9
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	

## Semaine 9

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine 10
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	

## Semaine 10

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine 11
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	

## Semaine 11

### Ce qui a été réalisé
Fixer les probleme qui ont ete souleve par le compte rendu sur le livrable 3 

### Difficultés rencontrées

### Objectifs pour la semaine 12
Rework les builder 
check que tout les tests sont fait et ok 
modifier la maniere de savoir si on a un batiment particulier et avoir aussi le nombre 
ajouter un excuteRandom dans toute les Actions où il y a un choice a avoir 	
relier les Actions avec un joueur


## Semaine 12

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour finaliser le projet
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	