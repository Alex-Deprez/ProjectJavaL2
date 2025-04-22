package action;


import gameUtil.building.Building;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Position;

import java.util.ArrayList;
import java.util.List;

public class Harvest extends Action{

    /**
     * Create the action Harvest
     * @param name the name of the action
     * @param map the map of the game
     */
    public Harvest(String name, GameMap map) {
        super(name, map);
    }

    /**
     * Will execute the harvest action, adding the resources of the biomes on which are every building of the player to his inventory
     * @param player the player that will execute the action
     * @throws Exception
     */
    public void execute(ConqueringPlayer player) throws Exception {
        for (Building building : player.getTerritory().keySet()){
            List<Position> posForBuilding = new ArrayList<>(player.getTerritory().get(building));

            for(Position pos : posForBuilding){
                player.addItem(map.getBoard().getCellAt(pos).getBiome().getResource(), map.getBoard().getCellAt(pos).getBuilding().getHarvestRate());
            }

        }

    }
    /**
     * The harvest action is automatic, it doesn't need to have condition
     * @param player the player that will execute the action
     * @return true in any case
     * @throws Exception
     */
    public boolean canExecute(ConqueringPlayer player) throws Exception {
        return true;
    }
}
