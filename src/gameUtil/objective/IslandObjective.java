package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;

public class IslandObjective implements Objective {
    private final int targetIslands;

    public IslandObjective(int targetIslands) {
        this.targetIslands = targetIslands;
    }

    public boolean isCompleted(ConqueringPlayer player,GameMap map) {
        if(player.getConqueredIsland().size() >= targetIslands){
            for(String island : map.getIslands().keySet()) {
                if(player.getConqueredIsland().get(island)!= null) {
                    if (player.getConqueredIsland().get(island) >= map.getIslands().get(island).size()) {
                        return true; 
                    } else {
                        return false; 
                        
                    }
                }
            }
        }
        return false;     
    }

    public String toString() {
        return "You have to be on  "+ targetIslands + " islands";
    }

}
