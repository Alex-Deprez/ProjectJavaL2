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

    public ConqueredCellObjective(int targetCells) {
        this.targetCells = targetCells;
    }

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
