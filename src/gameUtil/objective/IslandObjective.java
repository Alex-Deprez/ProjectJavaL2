package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;

public class IslandObjective implements Objective {
    private int targetIslands;

    public IslandObjective(int targetIslands) {
        this.targetIslands = targetIslands;
    }

    public boolean isCompleted(ConqueringPlayer player,GameMap map) {
        return player.getConqueredIsland().size() >= targetIslands;
    }

    public String toString() {
        return "You have to be on  "+ targetIslands + " islands";
    }

}
