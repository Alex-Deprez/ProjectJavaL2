package action;

import gameUtil.building.*;
import gameUtil.player.Player;
import util.Board;
import util.InvalidPositionException;
import util.Position;
import java.util.ArrayList;


//JAVADOC
public class Build extends Action{

    private final ArrayList<Building> buildings;

	// JAVADOC
    public Build(String name, ArrayList<Building> buildings) {
        super(name);
        this.buildings = buildings;
    }

	// JAVADOC
    public void execute(Board board, Player player)  throws InvalidPositionException{
        Position position;
        Building building;
        building = ChooseBuilding.choose(this.buildings);
        position = ChoosePosition.choose(board);
        board.getCellAt(position).setBuilding(building);
    }
    
	// JAVADOC
    public void addBuilding(Building building) {
        this.buildings.add(building);
    }

	// JAVADOC
    public boolean canExecute(Board board,Position position) throws InvalidPositionException {
        return board.getCellAt(position).fieldIsEmpty();
    }
}
