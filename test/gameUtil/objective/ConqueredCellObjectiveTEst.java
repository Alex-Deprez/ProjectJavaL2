package gameUtil.objective;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import map.GameMap;
import util.Position;
import gameUtil.building.Army;
import gameUtil.player.AresPlayer;
import gameUtil.building.Building;
import action.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class ConqueredCellObjectiveTEst {
    
    
    private GameMap map;
    private ConqueredCellObjective objective;
    private AresPlayer player;

    @BeforeEach
    public void setUp() throws Exception {
        this.map=  new GameMap(5 ,5);
        this.objective = new ConqueredCellObjective(1);
        List<Action> actions = new ArrayList<>();
        this.player = new AresPlayer("Player1",actions);
    }

    @Test
    public void  TestIsCompleted(){
        assertFalse(objective.isCompleted(player, map), "Objective should not be completed yet");
        Position position = this.map.getIslands().get("Island1").get(0);
        Building building = new Army(this.player);
        player.conquer(building,position,this.map.getIslandName(position));
        assertTrue(objective.isCompleted(player, map), "Objective should be completed now");
    }

}
