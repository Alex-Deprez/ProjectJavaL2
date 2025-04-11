package gameUtil.objective;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import map.GameMap;
import gameUtil.player.AresPlayer;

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
        this.objective = new ConqueredCellObjective(5);
        List<Action> actions = new ArrayList<>();
        this.player = new AresPlayer("Player1",actions);
    }

    @Test
    public void  TestIsCompleted(){
        assertFalse(objective.isCompleted(player, map), "Objective should not be completed yet");
       

    }

}
