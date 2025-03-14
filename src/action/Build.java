package action;

import gameUtil.biome.Sea;
import gameUtil.building.*;
import gameUtil.player.Player;
import util.Board;
import util.Direction;
import util.InvalidPositionException;
import util.Position;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import gameUtil.listchooser.*;


/**
 * Represent the Build action to build something on a cell
 */
public class Build extends Action{

    private final ArrayList<Building> buildings;

    /**
	 * Create the Build action
     * @param name the name of the action
     * @param buildings the list of building available
	 */
    public Build(String name, Board board, ArrayList<Building> buildings) {
        super(name, board);
        this.buildings = buildings;
    }



    /**
     * Will build a building on a given position by a player
     * @param board the board on which we will execute the action
     * @param player the player that will execute the action
     * @return the position where the Build action occured
     * @throws InvalidPositionException the position given is out of bound
     */
    public Position execute(Player player)  throws InvalidPositionException{
        Position position;
        Building building;
        building = ChooseBuilding.choose(this.buildings);
        position = ChoosePosition.choose(this.board);
        this.board.getCellAt(position).setBuilding(building);
        return position;
    }
    
    /**
	 * 
	 */
    public void addBuilding(Building building) {
        this.buildings.add(building);
    }

    /**
	 * 
	 */
    public boolean canExecute(Player player) throws InvalidPositionException {
        return true;
    }
}
