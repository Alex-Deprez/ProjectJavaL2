package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import gameUtil.building.Building;



public class ConqueredCellObjective {
    private int targetCells;

    public ConqueredCellObjective(int targetCells) {
        this.targetCells = targetCells;
    }

    public boolean isCompleted(ConqueringPlayer player, GameMap map) {
        int conqueredCells = 0;
        for (Building building : player.getTerritory().keySet()) {
 
            conqueredCells += player.getTerritory().get(building).size();
            
        }
        return conqueredCells >= targetCells;
    }
}
