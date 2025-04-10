package action;


import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.player.AresPlayer;
import gameUtil.building.*;
import map.CreateMap;
import map.GameMap;

import gameUtil.listchooser.*;
import util.Position;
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

        GameMap map = new GameMap(x, y);
       

        try {
            
            System.out.println(map.getBoard().displayableGrid());
            
        } catch (Exception e) {
            System.out.println(e);
        }
        //Couts

        EntitiesCost<Building> cost = new EntitiesCost<Building>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));

        //Divers
        ArrayList<Builder> buildings = new ArrayList<Builder>(Arrays.asList(new HarborBuilder(cost),new ArmyBuilder(cost)));
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));

        

        EntitiesCost<Building> costOfUpgrades = new EntitiesCost<Building>();
        costOfUpgrades.addCost(ArmyCamp.INSTANCE, new Cost(ADRequirements.ARMY_CAMP.get()));

        EntitiesCost<Consumable> costOfItems = new EntitiesCost<Consumable>();
        costOfItems.addCost(SecretWeapon.INSTANCE, new Cost(ADRequirements.SECRET_WEAPON.get()));


        


        //Actions
        List<Action> actionsOfTheGame = new ArrayList<>();

        actionsOfTheGame.add(new Build("buildNormal",map,buildings,cost));
        //fixe quand on modifira BuildWithRestriction
        actionsOfTheGame.add(new BuildWithRestriction("buildWithRestriction",map,buildings,cost));
        actionsOfTheGame.add(new Exchange("echange", map,ResourcesInGame));
        actionsOfTheGame.add(new UpgradeBuilding("upgrade",map,costOfUpgrades,new ArrayList<>(List.of(Army.INSTANCE))));
        actionsOfTheGame.add(new AddSoldier("adding",map));
        actionsOfTheGame.add(new Buy("buy",costOfItems));

        Exchange e1 = new Exchange("echange", map,ResourcesInGame);
        Buy b1 = new Buy("buy",costOfItems);
        AddSoldier a1 = new AddSoldier("adding",map);

        Position position;
        AresPlayer p1 = new AresPlayer("Routier",actionsOfTheGame);
        p1.setAllActions(actionsOfTheGame);
        Army arméeBase = new Army(p1);
        arméeBase.addSoldiers(5);
        System.out.println(p1.getControlTerritory());

        //Premiere action
        try{
            System.out.println("Veuillez placer votre premiere armée");
           
            position =  ChoosePosition.choose(map.getBoard());
            p1.addConqueredPosition(Army.INSTANCE,position);
            map.getBoard().getCellAt(position).setBuilding(arméeBase);
            System.out.println(p1.getName() + " a construit " + map.getBoard().getCellAt(position).getBuilding().getName() + " en "+ position);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        //set Ressources
        p1.updateControlTerritory(map.getIslandName(position));
        System.out.println(p1.getControlTerritory());
        for(Resource r : ResourcesInGame){
            p1.addItem(r,10);
        }
        p1.addItem(Soldier.INSTANCE,30);
        System.out.println(p1.getInventory());

        //Chooser
        InteractiveListChooser<Action> chooseAction = new InteractiveListChooser<Action>();


        try{
            for(int i = 0 ; i <  3 ; i++){
                Action act = (Action) chooseAction.choose("Choisissez une action à effectuer : ",p1.actualizeActions());
                if (act != null){
                    act.execute(p1);
                }
            }
            p1.displayInventory();

            if(e1.canExecute(p1)){
                e1.executeRandom(p1);
            }

            if(b1.canExecute(p1)){
                b1.executeRandom(p1);
            }

            if(a1.canExecute(p1)){
                a1.executeRandom(p1);
            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
