package action;


import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.player.AresPlayer;
import gameUtil.building.*;
import map.CreateMap;
import util.Board;
import util.Direction;
import gameUtil.listchooser.*;
import util.InvalidPositionException;
import util.Position;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Livrable3Ares {
    private static final int MIN_X = 10;
    private static final int MIN_Y = 10;
    private static final int MAX_X = 52;
    private static final int MAX_Y = 52;

    public static void usage(){
        System.out.println("Usage: java BuildingMain <xAxis> <yAxis>");
        System.out.println("  où <xAxis>(int>10) et <yAxis>(int>10) correspondent aux longueurs des axes x et y du plateau.");
        System.exit(0);
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            Livrable3Ares.usage();
        }
        int x = 10;
        int y = 10;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
            if (x < MIN_X || MAX_X < x || y < MIN_Y || MAX_Y < y) {
                Livrable3Ares.usage();
            }
        } catch (NumberFormatException e) {
            Livrable3Ares.usage();
        }

        CreateMap create = new CreateMap();
        Board board = new Board(x, y);

        try {
            create.generateMap(board);
            System.out.println(board.displayableGrid());
        } catch (Exception e) {
            System.out.println(e);
        }

        //Divers
        ArrayList<Building> buildings = new ArrayList<Building>(Arrays.asList(Harbor.INSTANCE, Army.INSTANCE));
        List<Direction> directions = Arrays.asList(Direction.N, Direction.S, Direction.W, Direction.E);
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));

        //Couts
        EntitiesCost cost = new EntitiesCost();
        EntitiesCost<Building> cost = new EntitiesCost();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));

        EntitiesCost<Building> costOfUpgrades = new EntitiesCost();
        costOfUpgrades.addCost(ArmyCamp.INSTANCE, new Cost(ADRequirements.ARMY_CAMP.get()));


        //Actions
        Build toBuildAres = new BuildWithRestriction("build",board,buildings,cost);
        Exchange e1 = new Exchange("echange", board,ResourcesInGame);
        UpgradeBuilding u1 = new UpgradeBuilding("upgrade",board,costOfUpgrades);
        AddSoldier adding = new AddSoldier("adding",board);



        AresPlayer p1 = new AresPlayer("Routier");


        for(Resource r : ResourcesInGame){
            p1.addItem(r,10);
        }
        p1.addItem(Soldier.INSTANCE,30);
        System.out.println(p1.getInventory());
        try{
            if(toBuildAres.canExecute(p1)){
                toBuildAres.execute(p1);
            }
            System.out.println(p1.getName() +" "+ p1.getInventory());
            if(toBuildAres.canExecute(p1)){
                System.out.println(board.displayableGrid());
                toBuildAres.execute(p1);
            }

            if(adding.canExecute(p1)){
                adding.execute(p1);
            }

            if(e1.canExecute(p1)){
                e1.execute(p1);
            }
            System.out.println(p1.getName() +" "+ p1.getInventory());
            if(u1.canExecute(p1)){
                u1.execute(p1);
            }

            p1.displayInventory();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }














    }
}
