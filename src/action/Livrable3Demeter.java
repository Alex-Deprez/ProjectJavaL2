package action;


import action.builder.Builder;
import action.builder.FarmBuilder;
import action.builder.HarborBuilder;
import gameUtil.building.*;
import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import action.builder.placementRule.DemeterRestriction;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.util.Input;
import gameUtil.player.DemeterPlayer;

import map.GameMap;

import util.Position;

import java.io.IOException;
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

    public static void main(String[] args) throws IOException {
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

        GameMap map = new GameMap(x, y);

        try {
            System.out.println(map.getBoard().displayableGrid()); 
        } catch (Exception e) {
            System.out.println(e);
        }

        //Couts

        EntitiesCost<Building> cost = new EntitiesCost<Building>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));

        EntitiesCost<Building> costOfUpgrades = new EntitiesCost<Building>();
        costOfUpgrades.addCost(AgrHolding.INSTANCE, new Cost(ADRequirements.AGR_HOLDING.get()));

        EntitiesCost<Consumable> costOfItems = new EntitiesCost<Consumable>();
        costOfItems.addCost(Thief.INSTANCE, new Cost(ADRequirements.THIEF.get()));
        //Divers
        DemeterRestriction restriction = new DemeterRestriction();
        ArrayList<Builder> buildings = new ArrayList<Builder>(Arrays.asList(new HarborBuilder(cost,restriction), new FarmBuilder(cost,restriction)));
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));

       

        //Actions
        List<Action> actionsOfTheGame = new ArrayList<>();

        actionsOfTheGame.add(new Build("buildNormal",map,buildings));
        actionsOfTheGame.add(new Exchange("echange", map,ResourcesInGame));
        actionsOfTheGame.add(new UpgradeBuilding("upgrade",map,costOfUpgrades,new ArrayList<>(List.of(Farm.INSTANCE))));
        actionsOfTheGame.add(new Buy("buy",costOfItems));
        actionsOfTheGame.add(new ExchangeWithHarbor("echangeWithHarbor", map,ResourcesInGame));
        Harvest harvest = new Harvest("harvest", map);


        Position position = null;
        
        System.out.println("Veuillez entrer le nombre de joueurs");
        int nbChoosed = Input.readInt();
        List<DemeterPlayer> listeJoueurs = new ArrayList<DemeterPlayer>();
        for(int i = 0; i < nbChoosed;i++){
            System.out.println("Nom du joueur numero : " + (i+1));
            String nom = Input.readString();
            listeJoueurs.add(new DemeterPlayer(nom,actionsOfTheGame));

        }

        actionsOfTheGame.add(new Steal("steal",listeJoueurs,ResourcesInGame));


        Farm farmBase = new Farm(listeJoueurs.get(0));

        boolean done = false;
        while(!done){
            try{
                System.out.println("Veuillez placer votre premiere ferme");

                position = ChoosePosition.choose(map.getBoard());
                listeJoueurs.get(0).conquer(Farm.INSTANCE,position, map.getIslandName(position));
                listeJoueurs.get(0).setAllActions(actionsOfTheGame);
                map.getBoard().getCellAt(position).setBuilding(farmBase);
                System.out.println(listeJoueurs.get(0).getName() + " a construit " + map.getBoard().getCellAt(position).getBuilding().getName() + " en "+ position);
                done = true;
                map.getBoard().displayableGrid();
            } catch (Exception e) {
                System.out.println("Veuillez entrer une coordonnée valide");
            }
        }

        for(DemeterPlayer players : listeJoueurs){
            for(Resource r : ResourcesInGame){
                players.addItem(r,10);

            }
        }


        //Chooser
        InteractiveListChooser<Action> chooseAction = new InteractiveListChooser<Action>();

        System.out.println(listeJoueurs.get(0).getInventory());
        try{
            for(int i = 0 ; i <  3 ; i++){
                Action act = (Action) chooseAction.choose("Choisissez une action à effectuer : ",listeJoueurs.get(0).actualizeActions());
                if (act != null){
                    act.execute(listeJoueurs.get(0));
                }
                harvest.execute(listeJoueurs.get(0));
                System.out.println(map.getBoard().displayableGrid());

            }

            listeJoueurs.get(0).displayInventory();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
