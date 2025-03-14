package action;

import gameUtil.building.*;
import gameUtil.cost.*;
import gameUtil.building.Harbor;
import gameUtil.player.AresPlayer;
import map.CreateMap;
import gameUtil.item.*;
import util.*;
import java.util.*;


// marche plus
public class MainTempAction {
    public static void main(String[] args) {
        AresPlayer j1 = new AresPlayer("alex");
        Board board = new Board(10,10);
        Army a1 = new Army(j1);
        Harbor h1 = new Harbor(j1);
        Farm f1 = new Farm(j1);
        ArrayList<Building> Liste = new ArrayList<>(Arrays.asList(a1, h1, f1));
        //Build placeB1= new Build("place",board,Liste);
        Position pos = null;
        CreateMap create = new CreateMap();

        
        try {
            create.generateMap(board);
            System.out.println(board.displayableGrid());
            //placeB1.execute(board);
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
        	System.out.println("boo");
        	System.out.println(e);
        }
        
        EntitiesCost ecos = new EntitiesCost();
        ecos.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        ecos.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));
        ecos.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));

        try {
            System.out.println(ecos.stringCost(board.getCellAt(pos).getBuilding()));
        }
        catch(Exception e) {
            System.out.println(e);
        }
        System.out.println();
    }
}
