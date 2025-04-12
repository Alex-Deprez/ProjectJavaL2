package game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import action.Attack;
import action.Build;
import action.Buy;
import action.Exchange;
import action.Harvest;
import action.UpgradeBuilding;
import action.builder.FarmBuilder;
import action.builder.Builder;
import action.builder.HarborBuilder;

import action.builder.placementRule.DemeterRestriction;
import gameUtil.building.Farm;

import gameUtil.building.AgrHolding;
import gameUtil.building.Building;
import gameUtil.building.Harbor;
import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.Consumable;
import gameUtil.item.Ore;
import gameUtil.item.Resource;
import gameUtil.item.Sheep;
import gameUtil.item.Thief;
import gameUtil.item.Wheat;
import gameUtil.item.Wood;
import gameUtil.listchooser.ChoosePositionField;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.util.Input;
import gameUtil.objective.Objective;
import gameUtil.objective.PointObjectiveDemeter;
import gameUtil.player.DemeterPlayer;
import action.*;
import map.GameMap;
import util.ConsoleColor;
import util.InvalidPositionException;
import util.NonExistentEntityException;
import util.Position;

public class DemeterMain {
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
        cost.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));
        //Divers
        DemeterRestriction restriction = new DemeterRestriction();
        ArrayList<Builder> buildings = new ArrayList<>(Arrays.asList(new HarborBuilder(cost, restriction), new FarmBuilder(cost, restriction)));
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));
        EntitiesCost<Building> costOfUpgrades = new EntitiesCost<>();
        costOfUpgrades.addCost(AgrHolding.INSTANCE, new Cost(ADRequirements.AGR_HOLDING.get()));

        EntitiesCost<Consumable> costOfItems = new EntitiesCost<>();
        costOfItems.addCost(Thief.INSTANCE, new Cost(ADRequirements.THIEF.get()));
        
        //Actions
        List<Action> actionsOfTheGame = new ArrayList<>();
        actionsOfTheGame.add(new Build("build", map, buildings));
        actionsOfTheGame.add(new Exchange("echange", map, ResourcesInGame));
        actionsOfTheGame.add(new UpgradeBuilding("upgrade", map, costOfUpgrades, new ArrayList<>(List.of(Farm.INSTANCE))));
        actionsOfTheGame.add(new Buy("buy", costOfItems));
        actionsOfTheGame.add(new Attack("attack", map));

        Harvest harvest = new Harvest("Harvest", map);

        List<DemeterPlayer> listOfPlayers = new ArrayList<>();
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
                    listOfPlayers.add(new DemeterPlayer(name, actionsOfTheGame));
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

        System.out.println("\nEach player need to start with two Farm");
        for (int i = 0; i < numberOfPlayers; i++) {
            initializePlayerFarm(listOfPlayers.get(i), map);
        }
        System.out.println(map.getBoard().displayableGrid());
        System.out.println("The second Farm now");
        for (int i = (numberOfPlayers - 1); i >= 0; i--) {
            initializePlayerFarm(listOfPlayers.get(i), map);

        }


        //set Ressources
        for (DemeterPlayer player : listOfPlayers) {
            for (Resource r : ResourcesInGame) {
                player.addItem(r, 10);
            }
        }
        for (DemeterPlayer player : listOfPlayers) {
            player.displayInventory();
        }
        // mise en place de l'objectif secret
        Objective objective = new PointObjectiveDemeter(12);
        for (DemeterPlayer player : listOfPlayers) {
            player.setObjective(objective);
            
        }
        System.out.println( " To win the game  :" + objective.toString());


        //Chooser
        InteractiveListChooser<Action> chooseAction = new InteractiveListChooser<Action>();
        DemeterPlayer isPlaying = listOfPlayers.getLast();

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
    public static void initializePlayerFarm(DemeterPlayer player, GameMap map){
        System.out.println("Player " + player.getName() + " : " + " Choose a position for your Farm");
        Position position = ChoosePositionField.choose(map.getBoard());
        player.conquer(Farm.INSTANCE, position, map.getIslandName(position));
        Farm Farm = new Farm(player);
        try {
            map.getBoard().getCellAt(position).setBuilding(Farm);
            System.out.println(map.getBoard().displayableGrid());
        }
        catch (InvalidPositionException e) {
            System.out.println("Problem with the map the game can't be started please reload the game");
            System.exit(1);
        }
    }
    public static DemeterPlayer nextPlayer(DemeterPlayer player, List<DemeterPlayer> listOfPlayer) throws NonExistentEntityException {
        int i =0;
        for(DemeterPlayer DemeterPlayer : listOfPlayer){
            if(DemeterPlayer.equals(player)){
                return listOfPlayer.get((i + 1) % listOfPlayer.size());    
            }
            i++;
        }
        throw new NonExistentEntityException("Le joueur suivant n'existe pas");
    }
}