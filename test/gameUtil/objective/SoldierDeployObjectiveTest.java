package gameUtil.objective;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import gameUtil.building.Army;
import gameUtil.player.AresPlayer;
import map.GameMap;
import util.Position;
import action.Action;

public class SoldierDeployObjectiveTest {
       
    
    private GameMap map;
    private SoldierDeployObjective objective;
    private AresPlayer player;

    @BeforeEach
    public void setUp() throws Exception {
        this.map=  new GameMap(5 ,5);
        this.objective = new SoldierDeployObjective(1);
        List<Action> actions = new ArrayList<>();
        this.player = new AresPlayer("Player1",actions);
    }

    @Test
    public void  TestIsCompleted(){
        assertFalse(objective.isCompleted(player, map), "Objective should not be completed yet");
        Position position = this.map.getIslands().get("Island1").get(0);
        Army building = new Army(this.player);
        building.addSoldiers(1); // Set the number of soldiers to 1
        player.conquer(building,position,this.map.getIslandName(position));
        try{
            map.getBoard().getCellAt(position).setBuilding(building); // Set the building in the map
        }catch(Exception e){
            System.out.println("Error in SoldierDeployObjectiveTest: " + e.getMessage());
        }
        
        assertTrue(objective.isCompleted(player, map), "Objective should be completed now");
    }

}

