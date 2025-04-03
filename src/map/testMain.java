package map;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import action.*;
import gameUtil.building.*;
import gameUtil.cost.*;
import gameUtil.item.*;
import gameUtil.listchooser.*;
import gameUtil.player.*;

import util.*;

public class testMain {


    public static void main(String[] args) {

        

        CreateMap create = new CreateMap();
        Board board = new Board(20, 20);

        try {
            create.generateMap(board);
        } catch (Exception e) {
            System.out.println(e);
        }

        ArrayList<Building> buildings = new ArrayList<Building>(Arrays.asList(Harbor.INSTANCE, Army.INSTANCE));
        ArrayList<Resource> ResourcesInGame = new ArrayList<Resource>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));
        EntitiesCost<Building> cost = new EntitiesCost<Building>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));

        IslandDetector islandDetector = new IslandDetector(board);
        List<Action> actionsOfTheGame = new ArrayList<>();
        AresPlayer p1 = new AresPlayer("Routier",actionsOfTheGame);
        for(Resource r : ResourcesInGame){
            p1.addItem(r,10);
        }
        p1.addItem(Soldier.INSTANCE,30);

        
        int bat =0;
        while(bat<2){
            try{
                System.out.println(board.displayableGrid());
                Position position = ChoosePosition.choose(board);
                Building building = Army.INSTANCE.newInstanceOf(p1);
                board.getCellAt(position).setBuilding(building);
                p1.addConqueredPosition(building, position);
                p1.updateControlTerritory(islandDetector.getIslandName(position));
            }catch(Exception e){
                System.out.println(e);
            }
            bat++;
        }
        
        BuildWithRestriction toBuildAres = new BuildWithRestriction("build",board,buildings,cost);
        System.out.println(p1.getControlTerritory());

        try{
            System.out.println(board.displayableGrid());
            if(toBuildAres.canExecute(p1)){
                toBuildAres.execute(p1);
            }

        }catch(Exception e){
            System.out.println(e);
        }

        try{
            System.out.println(board.displayableGrid());
            if(toBuildAres.canExecute(p1)){
                toBuildAres.execute(p1);
            }
            System.out.println(board.displayableGrid());

        }catch(Exception e){
            System.out.println(e);
        }

        try{
            System.out.println(board.displayableGrid());
            if(toBuildAres.canExecute(p1)){
                toBuildAres.execute(p1);
            }
            System.out.println(board.displayableGrid());

        }catch(Exception e){
            System.out.println(e);
        }
    

    }
}

