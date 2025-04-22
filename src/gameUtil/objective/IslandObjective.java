package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;

public class IslandObjective implements Objective {
    private final int targetIslands;

    /**
     * construct the entity with a number of islands that need to be conquered
     * @param targetIslands the number of islands that need to be conquered
     */

    public IslandObjective(int targetIslands) {
        this.targetIslands = targetIslands;
    }

    /**
     * Will check if the player have at least a building in enough island and if at least one is full of the player's buildings
     * @param player the player we want to check the objective
     * @param map the actual map of the game
     * @return true if the condition is fulfilled false in the other case
     */
    public boolean isCompleted(ConqueringPlayer player,GameMap map) {
        if(player.getConqueredIsland().size() >= targetIslands){
            for(String island : map.getIslands().keySet()) {
                if(player.getConqueredIsland().get(island)!= null) {
                    if (player.getConqueredIsland().get(island) >= map.getIslands().get(island).size()) {
                        return true;
                    }
                }
            }
        }
        return false;     
    }

    public String toString() {
        return "You have to be on "+ targetIslands + " islands";
    }

}
