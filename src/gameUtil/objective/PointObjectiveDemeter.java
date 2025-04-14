package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import gameUtil.building.*;


public class PointObjectiveDemeter implements Objective {
    private final int targetPoints;

    public PointObjectiveDemeter(int targetPoints) {
        this.targetPoints = targetPoints;
    }

    @Override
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