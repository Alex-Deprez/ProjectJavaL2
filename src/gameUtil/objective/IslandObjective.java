package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;

public class IslandObjective {
    private int targetIslands;

    public IslandObjective(int targetIslands) {
        this.targetIslands = targetIslands;
    }

    public boolean isCompleted(ConqueringPlayer player) {
        return player.getConqueredIsland().size() >= targetIslands;
    }
}
