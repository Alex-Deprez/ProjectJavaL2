package gameUtil.objective;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import gameUtil.building.Building;
import gameUtil.building.Farm;
import gameUtil.player.DemeterPlayer;
import map.GameMap;
import util.Position;
import action.Action;

public class PointObjectiveDemeterTest {
    private GameMap map;
    private PointObjectiveDemeter objective;
    private DemeterPlayer player;

    @BeforeEach
    public void setUp() throws Exception {
        this.map=  new GameMap(5 ,5);
        this.objective = new PointObjectiveDemeter(1);
        List<Action> actions = new ArrayList<>();
        this.player = new DemeterPlayer("Player1",actions);
    }

    @Test
    public void  TestIsCompleted(){
        assertFalse(objective.isCompleted(player, map), "Objective should not be completed yet");
        Position position = this.map.getIslands().get("Island1").get(0);
        Building building = new Farm(this.player);
        player.conquer(building,position,this.map.getIslandName(position));
        assertTrue(objective.isCompleted(player, map), "Objective should be completed now");
    }

}
