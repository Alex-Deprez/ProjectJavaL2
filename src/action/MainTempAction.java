package action;
import gameUtil.building.*;
import gameUtil.building.Harbor;
import gameUtil.player.AresPlayer;
import map.CreateMap;
import util.*;

import java.util.*;

import static org.junit.Assert.assertTrue;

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
            System.out.println("nombre de bâtiments sur la map " + cpt);
        }
        catch(Exception e) {
            System.out.println(e);
        }
        System.out.println();
    }
}
