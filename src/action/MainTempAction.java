package action;

import gameUtil.building.*;
import gameUtil.building.Harbor;
import gameUtil.player.AresPlayer;
import map.CreateMap;
import gameUtil.item.*;
import util.*;
import java.util.*;


// JAVADOC
public class MainTempAction {
    public static void main(String[] args) {
        AresPlayer j1 = new AresPlayer("alex");
        Army a1 = new Army(j1);
        Harbor h1 = new Harbor(j1);
        Farm f1 = new Farm(j1);
        ArrayList<Building> Liste = new ArrayList<>(Arrays.asList(a1, h1, f1));
        Build placeB1= new Build("place",Liste);

        CreateMap create = new CreateMap();

        Board board = new Board(10,10);
        try {
            create.generateMap(board);
            System.out.println(board.displayableGrid());
            placeB1.execute(board,j1);
            int cpt = 0;
            for(int i=0; i< board.getXAxis(); i++){
                for(int j=0; j< board.getYAxis(); j++){
                    if(!board.getGrid()[i][j].fieldIsEmpty()){
                        cpt++;
                    }
                }
            }
            System.out.println("nombre de bâtiments sur la map est de " + cpt);
        }
        catch(Exception e) {
            System.out.println(e);
        }
        BuildingsCost b= new BuildingsCost();
        HashMap<Item,Integer> nbOre = new HashMap<>();
        HashMap<Item,Integer> nbWood = new HashMap<>();
        nbOre.put(Ore.INSTANCE,5);
        nbWood.put(Wood.INSTANCE,12);
        b.addCost(f1,nbOre);
        b.addCost(f1,nbWood);
        try {
            System.out.println(b.stringBuildingCost(new Farm(j1)));
        }
        catch(Exception e) {
            System.out.println(e);
        }
        System.out.println();
    }
}
