package gameUtil.objective;

import java.util.List;

import gameUtil.building.Army;
import gameUtil.building.ArmyCamp;
import gameUtil.player.ConqueringPlayer;
import util.Position;
import map.GameMap;

public class SoldierDeployObjective implements Objective {
    private final int targetSoldiers;

    public SoldierDeployObjective(int targetSoldiers) {
        this.targetSoldiers = targetSoldiers;
    }

    public boolean isCompleted(ConqueringPlayer player, GameMap map) {
        int currentSoldiers = 0;
        List<Position> territory = player.getTerritory().get(Army.INSTANCE);
        
        if(territory != null){
            for (Position soldiers : territory) {
                try{
                    Army b = (Army) map.getBoard().getCellAt(soldiers).getBuilding();
                    currentSoldiers += b.getNbSoldiers();
                }catch(Exception e){
                    System.out.println("Error in SoldierDeployObjective: " + e.getMessage());
                }
            }
        }
        
        territory = player.getTerritory().get(ArmyCamp.INSTANCE);
        if(territory != null){
            for (Position soldiers : territory) {
                try{
                    ArmyCamp b = (ArmyCamp) map.getBoard().getCellAt(soldiers).getBuilding();
                    currentSoldiers += b.getNbSoldiers();
                }catch(Exception e){
                    System.out.println("Error in SoldierDeployObjective: " + e.getMessage());
                }
            }
        }
        return currentSoldiers >= targetSoldiers;
    }

    public String toString(){
        return "You must have to deploy a number of Soldiers (put Soldier in army or army camp), this game , you must have to deploy " + targetSoldiers+ " soldiers";
    }
}
