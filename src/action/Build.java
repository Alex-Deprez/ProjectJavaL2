package action;
import gameUtil.building.*;
import util.Board;
import util.InvalidPositionException;
import util.Position;

import java.util.ArrayList;

public class Build extends Action{

    private ArrayList<Building> buildings;

    public Build(String name, ArrayList<Building> buildings) {
        super(name);
        this.buildings = buildings;
    }

    public void execute(Board board)  {
        Position position = null;


        while(position == null) {
            position = ChoosePosition.choose();
        }
    }
    public void addBuilding(Building building) {
        this.buildings.add(building);
    }


    private boolean canExecute(Board board,Position position) throws InvalidPositionException {
        return board.getCellAt(position).fieldIsEmpty();
    }
}
