package gameUtil.objective;

import java.util.List;

import gameUtil.building.Army;
import gameUtil.building.ArmyCamp;
import gameUtil.player.ConqueringPlayer;
import util.Position;
import map.GameMap;

public class SoldierDeployObjective {
    private int targetSoldiers;

    public SoldierDeployObjective(int targetSoldiers) {
        this.targetSoldiers = targetSoldiers;
    }

    public boolean isCompleted(ConqueringPlayer player, GameMap map) {
        int currentSoldiers = 0;
        List<Position> territory = player.getTerritory().get(Army.INSTANCE);
        for (Position soldiers : territory) {
            try{
                Army b = (Army) map.getBoard().getCellAt(soldiers).getBuilding();
                currentSoldiers += b.getNbSoldiers();
            }catch(Exception e){
                System.out.println("Error in SoldierDeployObjective: " + e.getMessage());
            }
        }
        territory = player.getTerritory().get(ArmyCamp.INSTANCE);
        for (Position soldiers : territory) {
            try{
                Army b = (Army) map.getBoard().getCellAt(soldiers).getBuilding();
                currentSoldiers += b.getNbSoldiers();
            }catch(Exception e){
                System.out.println("Error in SoldierDeployObjective: " + e.getMessage());
            }
        }
        return currentSoldiers >= targetSoldiers;
    }
}
