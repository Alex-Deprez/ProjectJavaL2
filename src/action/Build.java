package action;
import gameUtil.building.*;
import gameUtil.player.Player;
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

    public void execute(Board board, Player player)  throws InvalidPositionException{
        Position position;
        Building building;
        building = ChooseBuilding.choose(this.buildings);
        position = ChoosePosition.choose(board);
        board.getCellAt(position).setBuilding(building);
    }
    public void addBuilding(Building building) {
        this.buildings.add(building);
    }


    private boolean canExecute(Board board,Position position) throws InvalidPositionException {
        return board.getCellAt(position).fieldIsEmpty();
    }
}
