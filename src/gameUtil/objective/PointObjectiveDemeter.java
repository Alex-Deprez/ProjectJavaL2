package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import gameUtil.building.*;


public class PointObjectiveDemeter implements Objective {
    private final int targetPoints;

    /**
     * construct the entity with a number of points required
     * @param targetPoints the number of points required
     */
    public PointObjectiveDemeter(int targetPoints) {
        this.targetPoints = targetPoints;
    }

    @Override
    /**
     * Will check if the player has enough point (one point per farm, two per Agriculture Holding and 2 per new islands conquered)
     * @param player the player we want to check the objective
     * @param map the actual map of the game
     * @return true if the condition is fulfilled false in the other case
     */
    public boolean isCompleted(ConqueringPlayer player, GameMap map) {
        int currentPoints = 0;
        currentPoints += player.getNumberOf(Farm.INSTANCE);
        currentPoints += player.getNumberOf(AgrHolding.INSTANCE)*2;
        if(player.getConqueredIsland().size()==2){
            currentPoints++;
        }
        if(player.getConqueredIsland().size()>2){
            currentPoints+=2;
        }
        System.out.println(player.getName() + " currently have " + currentPoints + " points");
        return currentPoints >= targetPoints;
    }

    public String toString() {
        return "You must have "+ targetPoints + " points";
    }
}