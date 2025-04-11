package game;

import action.*;
import action.builder.ArmyBuilder;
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
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.util.Input;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.InvalidPositionException;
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
        System.out.println("Enter map size (width and height, both >10), then the number of players (must be 2).");
        System.out.println("Restart the game.");
        System.exit(0);
    }

    public static void main(String[] args) {
        System.out.println("Starting AresGame");

        if (args.length != 3) {
            usage();
        }
        int x = 10;
        int y = 10;
        int numberOfPlayers = 2;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
            numberOfPlayers = Integer.parseInt(args[2]);
            if (x < MIN_X || MAX_X < x || y < MIN_Y || MAX_Y < y || numberOfPlayers < 2) {
                usage();
            }
        } catch (NumberFormatException e) {
            action.Livrable3Ares.usage();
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


        //Actions
        List<Action> actionsOfTheGame = new ArrayList<>();
        actionsOfTheGame.add(new Build("build", map, buildings));
        //fixe quand on modifira BuildWithRestriction
        actionsOfTheGame.add(new Exchange("echange", map, ResourcesInGame));
        actionsOfTheGame.add(new UpgradeBuilding("upgrade", map, costOfUpgrades, new ArrayList<>(List.of(Army.INSTANCE))));
        actionsOfTheGame.add(new AddSoldier("adding", map));
        actionsOfTheGame.add(new Buy("buy", costOfItems));
        Position position = null;

        List<ConqueringPlayer> listOfPlayers = new ArrayList<>();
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
                    uniqueName = true;
                } else {
                    System.out.println("Player names must be unique.");
                }
            }
        }


        System.out.print("The game has started with this map\n");
        System.out.println(map.getBoard().displayableGrid());

        System.out.println("\nAnd with these players");
        for(int i = 0; i < numberOfPlayers; i++) {
            System.out.println("Player " + (i + 1) + ": " + listOfPlayers.get(i).getName());
        }

        System.out.println("\nEach player need to start with two army");
        for(int i = 0; i < numberOfPlayers; i++) {
            initializePlayerArmy(listOfPlayers.get(i),map);
        }
        System.out.println(map.getBoard().displayableGrid());
        System.out.println("The second Army now");
        for(int i = (numberOfPlayers -1); i >= 0; i--) {
            initializePlayerArmy(listOfPlayers.get(i),map);

        }

        /*
        //Premiere action
        boolean done = false;



        while(!done){
            try {
                System.out.println("Veuillez placer votre premiere armée");
                position = ChoosePosition.choose(map.getBoard());
                System.out.println("test4");
                p1.conquer(Army.INSTANCE, position,map.getIslandName(position));
                map.getBoard().getCellAt(position).setBuilding(armeeBase);
                System.out.println(p1.getName() + " a construit " + map.getBoard().getCellAt(position).getBuilding().getName() + " en " + position);
                done = true;
                System.out.println(map.getBoard().displayableGrid());
            } catch (Exception e) {
                System.out.println("Veuillez entrer une coordonnée valide");
            }
        }
        //set Ressources
        for (Resource r : ResourcesInGame) {
            p1.addItem(r, 10);
        }

        //Chooser
        InteractiveListChooser<Action> chooseAction = new InteractiveListChooser<Action>();


        try {
            for (int i = 0; i < 3; i++) {
                Action act = (Action) chooseAction.choose("Choisissez une action à effectuer : ", p1.actualizeActions());
                if (act != null) {
                    act.execute(p1);
                }
            }
            p1.displayInventory();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }*/
    }
    public static void initializePlayerArmy(ConqueringPlayer player, GameMap map){
        System.out.println("Player " + player.getName() + " : " + " Choose a position for your army");
        Position position = ChoosePosition.choose(map.getBoard());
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

}
