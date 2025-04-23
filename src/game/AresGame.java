package game;

import action.*;
import action.builder.*;
import action.builder.Builder;
import action.builder.HarborBuilder;
import action.builder.placementRule.AresRestriction;
import gameUtil.building.Army;
import gameUtil.building.ArmyCamp;
import gameUtil.building.Building;
import gameUtil.building.Harbor;
import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.listchooser.ChoosePositionField;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.RandomListChooser;
import gameUtil.listchooser.util.Input;
import gameUtil.objective.ConqueredCellObjective;
import gameUtil.objective.IslandObjective;
import gameUtil.objective.Objective;
import gameUtil.objective.SoldierDeployObjective;
import gameUtil.player.AresPlayer;
import map.GameMap;
import util.ConsoleColor;
import util.InvalidPositionException;
import util.NonExistentEntityException;
import util.Position;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class AresGame {

    private static final int MIN_X = 10;
    private static final int MIN_Y = 10;
    private static final int MAX_X = 52;
    private static final int MAX_Y = 52;

    public static void usage() {
        System.out.println("Enter map size (width and height, both >= 10), then the number of players (at least 2).");
        System.out.println("Restart the game.");
        System.exit(1);
    }

    public static void main(String[] args) {
        System.out.println("Starting AresGame");

        if (args.length != 3) {
            usage();
        }
        int x, y, numberOfPlayers;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
            numberOfPlayers = Integer.parseInt(args[2]);
            if (x < MIN_X || MAX_X < x || y < MIN_Y || MAX_Y < y || numberOfPlayers < 2) {
                usage();
                return;
            }
        } catch (NumberFormatException e) {
            usage();
            return;
        }
        GameMap map = new GameMap(x, y);
        //Couts
        EntitiesCost<Building> cost = new EntitiesCost<>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));
        //Divers
        AresRestriction restriction = new AresRestriction(map);
        ArrayList<Builder> buildings = new ArrayList<>(Arrays.asList(new HarborBuilder(cost, restriction), new ArmyBuilder(cost, restriction)));
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));
        EntitiesCost<Building> costOfUpgrades = new EntitiesCost<>();
        costOfUpgrades.addCost(ArmyCamp.INSTANCE, new Cost(ADRequirements.ARMY_CAMP.get()));

        EntitiesCost<Consumable> costOfItems = new EntitiesCost<>();
        costOfItems.addCost(SecretWeapon.INSTANCE, new Cost(ADRequirements.SECRET_WEAPON.get()));
        costOfItems.addCost(Soldier.INSTANCE,new Cost(ADRequirements.ARMY.get()));
        //Actions
        List<Action> actionsOfTheGame = new ArrayList<>();
        actionsOfTheGame.add(new Build("build", map, buildings,false));
        actionsOfTheGame.add(new Exchange("echange", map, ResourcesInGame));
        actionsOfTheGame.add(new UpgradeBuilding("upgrade", map, costOfUpgrades, new ArrayList<>(List.of(Army.INSTANCE))));
        actionsOfTheGame.add(new AddSoldier("adding", map));
        actionsOfTheGame.add(new Buy("buy", costOfItems));
        actionsOfTheGame.add(new Attack("attack", map));

        Harvest harvest = new Harvest("Harvest", map);

        List<AresPlayer> listOfPlayers = new ArrayList<>();
        List<String> nameOfPlayers = new ArrayList<>();
        String name = " ";
        boolean uniqueName;
        System.out.println("Please choose the names of all players:");
        for (int i = 0; i < numberOfPlayers; i++) {
            uniqueName = false;
            while (name.equals(" ") || !uniqueName) {
                System.out.println("Enter the name of player " + (i + 1) + ":");
                name = Input.readString();
                if (!nameOfPlayers.contains(name)) {
                    nameOfPlayers.add(name);
                    listOfPlayers.add(new AresPlayer(name, actionsOfTheGame));
                    listOfPlayers.get(i).setColor(ConsoleColor.FOREGROUNDS[i% ConsoleColor.FOREGROUNDS.length]);
                    uniqueName = true;
                } else {
                    System.out.println("Player names must be unique.");
                }
            }
        }


        System.out.print("The game has started with this map\n");
        System.out.println(map.getBoard().displayableGrid());

        System.out.println("\nAnd with these players");
        for (int i = 0; i < numberOfPlayers; i++) {
            System.out.println("Player " + (i + 1) + ": " + listOfPlayers.get(i).getName());
        }

        System.out.println("\nEach player need to start with two army");
        for (int i = 0; i < numberOfPlayers; i++) {
            initializePlayerArmy(listOfPlayers.get(i), map);
        }
        System.out.println(map.getBoard().displayableGrid());
        System.out.println("The second Army now");
        for (int i = (numberOfPlayers - 1); i >= 0; i--) {
            initializePlayerArmy(listOfPlayers.get(i), map);

        }


        //set Ressources
        for (AresPlayer player : listOfPlayers) {
            for (Resource r : ResourcesInGame) {
                player.addItem(r, 10);
            }
        }
        for (AresPlayer player : listOfPlayers) {
            player.displayInventory();
        }
        // mise en place de l'objectif secret
        List<Objective> objectives = new ArrayList<>();
        objectives.add(new ConqueredCellObjective(10));
        objectives.add(new IslandObjective(map.getIslands().size()/2));
        objectives.add(new SoldierDeployObjective(100));
        Objective objective;
        RandomListChooser<Objective> randomListChooser = new RandomListChooser<>();
        for (AresPlayer player : listOfPlayers) {
            objective = randomListChooser.choose("Random choose of your objective : " + player.getName(), objectives);
            player.setObjective(objective);
            System.out.println( player.getName() + " your objective is :" + objective.toString());
        }


        //Chooser
        InteractiveListChooser<Action> chooseAction = new InteractiveListChooser<Action>();
        AresPlayer isPlaying = listOfPlayers.get(listOfPlayers.size() - 1);

        while (!isPlaying.isWinner(map)) {
            
            try {
                isPlaying = nextPlayer(isPlaying, listOfPlayers);
                System.out.println("Player " + isPlaying.getName() + " it's your turn !");
                System.out.println("Your objective this game is : " + isPlaying.getObjective());
                Action act = (Action) chooseAction.choose("Choose the Action to Execute : ", isPlaying.actualizeActions());
                if (act != null) {
                    act.execute(isPlaying);
                }
                harvest.execute(isPlaying);
                isPlaying.displayInventory();
            } catch (Exception e){
                throw new RuntimeException(e);
            }
        }
        System.out.println("Player " + isPlaying.getName() + " is the winner !");
    }
    public static void initializePlayerArmy(AresPlayer player, GameMap map){
        System.out.println("Player " + player.getName() + " : " + " Choose a position for your army");
        Position position = ChoosePositionField.choose(map.getBoard());
        player.conquer(Army.INSTANCE, position, map.getIslandName(position));
        Army army = new Army(player);
        army.addSoldiers(1);
        try {
            map.getBoard().getCellAt(position).setBuilding(army);
            System.out.println(map.getBoard().displayableGrid());
        }
        catch (InvalidPositionException e) {
            System.out.println("Problem with the map the game can't be started please reload the game");
            System.exit(1);
        }
    }
    public static AresPlayer nextPlayer(AresPlayer player, List<AresPlayer> listOfPlayer) throws NonExistentEntityException {
        int i =0;
        for(AresPlayer AresPlayer : listOfPlayer){
            if(AresPlayer.equals(player)){
                return listOfPlayer.get((i + 1) % listOfPlayer.size());    
            }
            i++;
        }
        throw new NonExistentEntityException("Le joueur suivant n'existe pas");
    }

}
