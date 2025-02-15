package gameUtil.building;

import gameUtil.biome.Sea;
import gameUtil.item.*;
import gameUtil.player.AresPlayer;
import gameUtil.player.DemeterPlayer;
import java.util.*;
import map.CreateMap;
import util.*;
import util.NonExistentBuildingException;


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

        List<Direction> directions = Arrays.asList(Direction.N, Direction.S, Direction.W, Direction.E);

        DemeterPlayer p1 = new DemeterPlayer("Alice");
        AresPlayer p2 = new AresPlayer("Bob");
        ArrayList<Building> listBuild = new ArrayList<Building>();
        listBuild.add(new Farm(p1));
        listBuild.add(new AgrHolding(p1));
        listBuild.add(new Harbor(p1));
        listBuild.add(new Army(p2));
        listBuild.add(new ArmyCamp(p2));

        BuildingsCost cost = new BuildingsCost();
        cost.addCost(Harbor.INSTANCE, new HashMap<>(Map.of(Sheep.INSTANCE, 2, Wood.INSTANCE, 1)));
        cost.addCost(Farm.INSTANCE, new HashMap<>(Map.of(Ore.INSTANCE, 1, Wood.INSTANCE, 1)));
        cost.addCost(AgrHolding.INSTANCE, new HashMap<>(Map.of(Sheep.INSTANCE, 1, Wood.INSTANCE, 2, Wheat.INSTANCE, 1)));
        cost.addCost(Army.INSTANCE, new HashMap<>(Map.of(Sheep.INSTANCE, 1, Wood.INSTANCE, 1)));
        cost.addCost(ArmyCamp.INSTANCE, new HashMap<>(Map.of(Ore.INSTANCE, 3, Wood.INSTANCE, 2)));
        for(Building build : listBuild){
            try{
                System.out.println(cost.stringBuildingCost(build));
            } catch (NonExistentBuildingException e) {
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
                        if(listBuild.get(indexListBuild).getName() == Harbor.INSTANCE.getName()){
                            while((!shore) && (indexDir < directions.size())){
                                Position posNeighbor = new Position(pos.getX() + directions.get(indexDir).getDeltaX(), pos.getY() + directions.get(indexDir).getDeltaY());
                                if(board.isInGrid(posNeighbor) && board.getCellAt(posNeighbor).getBiome() == Sea.INSTANCE){
                                    board.getCellAt(pos).setBuilding(listBuild.get(indexListBuild));
                                    shore = true;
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
                        }
                        System.out.println(listBuild.get(indexListBuild).toString() +" " + board.getCellAt(pos).getBiome().getResource().toString() +" and has been set on " + board.getCellAt(pos).getBiome().toString() + " " +pos.toString());
                        indexListBuild++;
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
