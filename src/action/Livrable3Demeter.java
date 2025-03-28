package action;


import gameUtil.building.*;
import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.player.DemeterPlayer;
import map.CreateMap;
import util.Board;
import util.Position;

import java.util.ArrayList;
import java.util.Arrays;

public class Livrable3Demeter {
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
            Livrable3Demeter.usage();
        }
        int x = 10;
        int y = 10;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
            if (x < MIN_X || MAX_X < x || y < MIN_Y || MAX_Y < y) {
                Livrable3Demeter.usage();
            }
        } catch (NumberFormatException e) {
            Livrable3Demeter.usage();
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
        ArrayList<Building> buildings = new ArrayList<Building>(Arrays.asList(Harbor.INSTANCE, Farm.INSTANCE));
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));

        //Couts

        EntitiesCost<Building> cost = new EntitiesCost<Building>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));

        EntitiesCost<Building> costOfUpgrades = new EntitiesCost<Building>();
        costOfUpgrades.addCost(AgrHolding.INSTANCE, new Cost(ADRequirements.AGR_HOLDING.get()));

        EntitiesCost<Consumable> costOfItems = new EntitiesCost<Consumable>();
        costOfItems.addCost(Thief.INSTANCE, new Cost(ADRequirements.THIEF.get()));

        Buy buyingItems = new Buy("buy",costOfItems);

        //Actions
        Build toBuild = new Build("buildNormal",board,buildings,cost);
        Exchange e1 = new Exchange("echange", board,ResourcesInGame);
        UpgradeBuilding u1 = new UpgradeBuilding("upgrade",board,costOfUpgrades);

        Position position;
        DemeterPlayer p1 = new DemeterPlayer("Varre");

        Farm farmBase = new Farm(p1);
        try{
            System.out.println("Veuillez placer votre premiere ferme");
            position = ChoosePosition.choose(board);
            p1.addConqueredPosition(Farm.INSTANCE,position);
            board.getCellAt(position).setBuilding(farmBase);
            System.out.println(p1.getName() + " a construit " + board.getCellAt(position).getBuilding().getName() + " en "+ position);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        for(Resource r : ResourcesInGame){
            p1.addItem(r,10);
        }
        System.out.println(p1.getInventory());
        try{

            if (toBuild.canExecute(p1)){
                toBuild.execute(p1);
                System.out.println(p1.getName() +" "+ p1.getInventory());
            }

            if(e1.canExecute(p1)){
                e1.execute(p1);
            }
            System.out.println(p1.getName() +" "+ p1.getInventory());

            System.out.println(p1.getName() +" "+ p1.getTerritory());
            if(u1.canExecute(p1)){
                u1.execute(p1);
            }

            if(buyingItems.canExecute(p1) && (p1.getInventory().get(Thief.INSTANCE) == null)){
                buyingItems.execute(p1);
            }
            if(buyingItems.canExecute(p1) && (p1.getInventory().get(Thief.INSTANCE) == null)){
                buyingItems.execute(p1);
            }

            p1.displayInventory();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }














    }
}
