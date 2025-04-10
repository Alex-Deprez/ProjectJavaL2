package action;


import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.item.rules.construction.AresRestriction;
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

        System.out.println("Test1");
        GameMap map = new GameMap(x, y);


        try {
            System.out.println("test2");
            System.out.println(map.getBoard().displayableGrid());

        } catch (Exception e) {
            System.out.println(e);
        }
        //Couts

        EntitiesCost<Building> cost = new EntitiesCost<Building>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));

        //Divers
        AresRestriction restriction = new AresRestriction(map);
        ArrayList<Builder> buildings = new ArrayList<Builder>(Arrays.asList(new HarborBuilder(cost, restriction), new ArmyBuilder(cost,restriction)));
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));


        EntitiesCost<Building> costOfUpgrades = new EntitiesCost<Building>();
        costOfUpgrades.addCost(ArmyCamp.INSTANCE, new Cost(ADRequirements.ARMY_CAMP.get()));

        EntitiesCost<Consumable> costOfItems = new EntitiesCost<Consumable>();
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
        AresPlayer p1 = new AresPlayer("Routier", actionsOfTheGame);
        p1.setAllActions(actionsOfTheGame);
        Army arméeBase = new Army(p1);
        arméeBase.addSoldiers(5);
        System.out.println(p1.getControlTerritory());
        System.out.println("test3");
        
        //Premiere action
        boolean done = false;
        while(!done){
            try {
                System.out.println("Veuillez placer votre premiere armée");

                position = ChoosePosition.choose(map.getBoard());
                System.out.println("test4");
                p1.addConqueredPosition(Army.INSTANCE, position);
                map.getBoard().getCellAt(position).setBuilding(arméeBase);
                System.out.println(p1.getName() + " a construit " + map.getBoard().getCellAt(position).getBuilding().getName() + " en " + position);
                done = true;
            } catch (Exception e) {
                System.out.println("Veuillez entrer une coordonnée valide");
            }
        }


        //set Ressources
        p1.updateControlTerritory(map.getIslandName(position));
        System.out.println(p1.getControlTerritory());
        for (Resource r : ResourcesInGame) {
            p1.addItem(r, 10);
        }

        System.out.println(p1.getInventory());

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

    }
}
