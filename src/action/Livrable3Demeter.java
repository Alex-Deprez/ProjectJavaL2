package action;


import gameUtil.building.*;
import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.DemeterPlayer;
import map.CreateMap;
import util.Board;
import util.Position;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
        List<Action> actionsOfTheGame = new ArrayList<>();

        actionsOfTheGame.add(new Build("buildNormal",board,buildings,cost));
        actionsOfTheGame.add(new Exchange("echange", board,ResourcesInGame));
        actionsOfTheGame.add(new UpgradeBuilding("upgrade",board,costOfUpgrades));
        actionsOfTheGame.add(new Buy("buy",costOfItems));
        actionsOfTheGame.add(new ExchangeWithHarbor("echangeWithHarbor", board,ResourcesInGame));

        Position position;
        DemeterPlayer p1 = new DemeterPlayer("Varre",actionsOfTheGame);

        Farm farmBase = new Farm(p1);
        try{
            System.out.println("Veuillez placer votre premiere ferme");
            ChoosePosition chooser = new ChoosePosition();
            position = chooser.choose(board);
            p1.addConqueredPosition(Farm.INSTANCE,position);
            p1.setAllActions(actionsOfTheGame);
            board.getCellAt(position).setBuilding(farmBase);
            System.out.println(p1.getName() + " a construit " + board.getCellAt(position).getBuilding().getName() + " en "+ position);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        for(Resource r : ResourcesInGame){
            p1.addItem(r,10);
        }

        //Chooser
        InteractiveListChooser chooseAction = new InteractiveListChooser();

        System.out.println(p1.getInventory());
        try{
            for(int i = 0 ; i <  3 ; i++){
                Action act = (Action) chooseAction.choose("Choisissez une action à effectuer : ",p1.actualizeActions());
                if (act != null){
                    act.execute(p1);
                }
            }

            p1.displayInventory();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
