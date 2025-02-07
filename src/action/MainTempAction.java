package action;
import gameUtil.building.Building;
import map.CreateMap;
import util.*;

import java.util.ArrayList;

public class MainTempAction {
    public static void main(String[] args) {
        Build placeB1= new Build("place",new ArrayList<Building>());

        CreateMap create = new CreateMap();

        Board board = new Board(10,10);
        try {
            create.generateMap(board);
            System.out.println(board.displayableGrid());
        }
        catch(Exception e){
            System.out.println(e);
        }
        placeB1.execute(board);
        System.out.println();
    }
}
