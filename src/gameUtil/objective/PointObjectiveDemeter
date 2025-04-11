package Objective;

public class PointObjectiveDemeter implements Objective {
    private int targetPoints;

    public PointObjectiveDemeter(int targetPoints) {
        this.targetPoints = targetPoints;
    }

    @Override
    public boolean isCompleted(ConqueringPlayer player, GameMap map) {
        int currentPoints = 0;
        currentPoints += player.getNumberOf(Farm.getInstance());
        currentPoints += player.getNumberOf(AgrHoldinga.getInstance())*2;
        if(player.getConqueredIsland().size()==2){
            currentPoints++;
        }
        if(player.getConqueredIsland().size()>2){
            currentPoints+=2;
        }
        return currentPoints >= targetPoints;
    }

    public String toString() {
        return "You must have "+ targetPoints + " points";
    }
}