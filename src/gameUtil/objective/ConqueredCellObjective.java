package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import gameUtil.building.Building;



/**
 * The ConqueredCellObjective class represents an objective where a player
 * must conquer a specified number of cells on the game map to complete the objective.
 */
public class ConqueredCellObjective implements Objective{
    private final int targetCells;

    /**
     * construct the entity with a number of cells that need to be conquered
     * @param targetCells the number of cells that need to be conquered
     */
    public ConqueredCellObjective(int targetCells) {
        this.targetCells = targetCells;
    }

    /**
     * Will check if the player has conquered enough or more cells than required
     * @param player the player we want to check the objective
     * @param map the actual map of the game
     * @return true if the condition is fulfilled false in the other case
     */
    public boolean isCompleted(ConqueringPlayer player, GameMap map) {
        int conqueredCells = 0;
        for (Building building : player.getTerritory().keySet()) {
 
            conqueredCells += player.getTerritory().get(building).size();
            
        }
        System.out.println(player.getName() + "as conquered " + conqueredCells + " cells");
        return conqueredCells >= targetCells;
    }

    public String toString(){
        return "You must have to conquered a number of Cell (put build on a cell), this game , you need to conquer " + targetCells+ " cells";
    }
}
