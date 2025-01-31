# l2s4-projet-2025

# Equipe

- Louis GOLLIOT
- Zakary NOLLET
- Alex DEPREZ--PONTHIEUX
- Eliot GODIN

# Sujet

[Le sujet 2025](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2025.pdf)

# Livrables

Les paragraphes concernant les livrables doivent être rempli avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

### Atteinte des objectifs
Atteintes de objectifs : 

Pour atteindre le sobjectifs un certains nombre de choix on du etre effecté. voici ce que nous avons choisis pour ke livreble 1 : 

Modelisation du plateau : 

Il y a une classe plateau qui est un double tableau composer de tuiles . Pour parcourir avoir accées a toute les cases du tableau , nous avons mis en place un systeme  de position 
à la manière d'Othello. Les tuiles, elle stocke un batiment et un biome qui est relié a une ressource que le biome produit. Les biomes et les ressources sont des enumérations 
car ils ne bougent jamais c'est ce qui nous parrait le plus pertinent. 
Pour générer une carte pour le jeu, 


Nous avons atteint tous les objectifs pour ce livrable, pour cela nous avons du prendre un ceratin nombre de choix de modelisations pour les différentes parties.  

Pour la gestion des ressoursces, elle sera internalisé dans l'objet joueur qui sera spécifique à un jeu donné, avec un joueur "type" en superclasse.La recole des ressource se fera dans le joueur qui aura en attribut la luste des tuiles qu'il occupe et dans ces tuiles ce trouve les biomes et les batiments ce qui suffit pour produire les resources car les type de biomes sont relie au resource qu'il produise. 

Pour la partie génération du plateau on a sépare le plateau des tuiles des type de ces tuiles et la generation du palacement des tuiles. Le plateau est un double tableau qui sert a stocké les tuiles où le jeu prendra place. Les tuiles sont des objets qui stocke un batiment et un biome et on sais a qui appartient une tuile par l'attribut player du batiment pace sur le biome. On a fait ce choix car on considere qu'une ile appartient à quelqu'un à partir du moment ou il y a une batiment pose sur la tuile. 

### Difficultés restant à résoudre

## Livrable 2

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 3

### Atteinte des objectifs

### Difficultés restant à résoudre

## Livrable 4

### Atteinte des objectifs

### Difficultés restant à résoudre

# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et avant de quitter la salle. 

Pour chaque semaine on y trouvera :
- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## UML
[LucidChart : UML Diagram](https://lucid.app/lucidchart/36c2de95-641b-4f96-a240-348c1bc9b026/edit?view_items=EY8HoqgV.m3v&invitationId=inv_259f2f97-9eee-4309-bf2f-817356e93e57)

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
Discution sur comment faire evoluer les batiments . On a envisage plussieurs solution : 
- créer une methode upgrade par classe de batiment par jeu potentiel qui modifie le batiment de la cell par le batiment évolué
- faire l'evolution grace a une cell mis en attribut du batiment
- le faire depuis les regles du jeu 
- mettre en place un "evolutionneur "
solution choisie : option 1+3 mais return du batiment évolué et gestion du remplacement dans les règles du jeu
Et aussi code de tests sur la generation et ecriture de documentation.

### Difficultés rencontrées
- diifcultés relations humaines
- COMMUNICATION des intentions 

### Objectifs pour la semaine 4
- faire la documentation
- finir batiemnt
-reflechir pour la suite :  les actions   	

## Semaine 4

### Ce qui a été réalisé
Avance sur le compte rendu du livrable 1 , améliaration de la création de la carte, évolution des noms de classe pour les batiments, code de la methode getIsland qui détecte le nombre d'ile et renvoie les tuiles  qui composent une ile , création d'une classe qui va repertorié tous les prix des batiments ,création de la sous classe ConqueringPlayer qui serviras dans ares.

### Difficultés rencontrées
revision de la vision sur les enums de biomes et resources.
### Objectifs pour la semaine 5
- FAIRE LES DOCS !!!!
- bien faire les packages
- finir de completer la partie livreable 1

## Semaine 5

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour la semaine 6
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	

## Semaine 6

### Ce qui a été réalisé

### Difficultés rencontrées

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

### Difficultés rencontrées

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

### Difficultés rencontrées

### Objectifs pour la semaine 12
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	

## Semaine 12

### Ce qui a été réalisé

### Difficultés rencontrées

### Objectifs pour finaliser le projet
- (Alex)	
- (Zakary)	
- (Louis)	
- (Eliot)	