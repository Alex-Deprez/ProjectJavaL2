package gameUtil.building;

import action.Action;
import gameUtil.biome.Sea;
import gameUtil.player.AresPlayer;
import gameUtil.player.DemeterPlayer;
import java.util.*;
import map.CreateMap;
import util.*;
import gameUtil.cost.*;


// JAVADOC
public class Livrable2 {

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
            Livrable2.usage();
        }
        int x = 10;
        int y = 10;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
            if (x < MIN_X || MAX_X < x || y < MIN_Y || MAX_Y < y){
                Livrable2.usage();
            }
        } catch (NumberFormatException e) {
            Livrable2.usage();
        }

        CreateMap create = new CreateMap();
        Board board = new Board(x,y);

        try {
            create.generateMap(board);
            System.out.println(board.displayableGrid());
        }
        catch(Exception e){
            System.out.println(e);
        }
        List<Action> actionsOfTheGame = new ArrayList<>();
        List<Direction> directions = Arrays.asList(Direction.N, Direction.S, Direction.W, Direction.E);

        DemeterPlayer p1 = new DemeterPlayer("Alice",actionsOfTheGame);
        AresPlayer p2 = new AresPlayer("Bob",actionsOfTheGame);
        ArrayList<Building> listBuild = new ArrayList<Building>();
        listBuild.add(new Farm(p1));
        listBuild.add(new AgrHolding(p1));
        listBuild.add(new Harbor(p1));
        listBuild.add(new Army(p2));
        listBuild.add(new ArmyCamp(p2));

        EntitiesCost<Building> cost = new EntitiesCost<Building>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));
        cost.addCost(AgrHolding.INSTANCE, new Cost(ADRequirements.AGR_HOLDING.get()));
        cost.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));
        cost.addCost(ArmyCamp.INSTANCE, new Cost(ADRequirements.ARMY_CAMP.get()));
        for(Building build : listBuild){
            try{
                System.out.println(cost.stringCost(build));
            } catch (NonExistentEntityException e) {
            	System.out.println();
                System.out.println(e);
            }
        }

        int indexListBuild = 0;
        int indexDir = 0;
        boolean shore = false;
        for(int j = 0; j < board.getYAxis(); j++){
            for(int i = 0; i < board.getXAxis(); i++){
                Position pos = new Position(i,j);
                try{
                    if((board.getCellAt(pos).getBiome() != Sea.INSTANCE) && (indexListBuild < listBuild.size())){
                        if(listBuild.get(indexListBuild).getName().equals(Harbor.INSTANCE.getName())){
                            while((!shore) && (indexDir < directions.size())){
                                Position posNeighbor = new Position(pos.getX() + directions.get(indexDir).getDeltaX(), pos.getY() + directions.get(indexDir).getDeltaY());
                                if(board.isInGrid(posNeighbor) && board.getCellAt(posNeighbor).getBiome() == Sea.INSTANCE){
                                    board.getCellAt(pos).setBuilding(listBuild.get(indexListBuild));
                                    shore = true;
                                    System.out.println(board.getCellAt(pos).getBiome().toString() + " " + pos.toString() + " : " + listBuild.get(indexListBuild).toString() + " " + board.getCellAt(pos).getBiome().getResource());
                                    indexListBuild++;
                                }
                                else{
                                    indexDir++;
                                }
                            }
                            indexDir = 0;
                            shore = false;
                        }
                        else{
                            board.getCellAt(pos).setBuilding((Building) listBuild.get(indexListBuild));
                            System.out.println(board.getCellAt(pos).getBiome().toString() + " " + pos.toString() + " : " + listBuild.get(indexListBuild).toString() + " " + board.getCellAt(pos).getBiome().getResource());
                            indexListBuild++;
                        }
                    }
                } catch (InvalidPositionException e) {System.out.println(e);}
            }
        }
        try {
            System.out.println(board.displayableGrid());
        }
        catch(Exception e){
            System.out.println(e);
        };
    }
}
