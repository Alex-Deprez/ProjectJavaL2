package action;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


import gameUtil.building.Army;
import gameUtil.building.Farm;
import gameUtil.item.*;
import gameUtil.player.ConqueringPlayer;
import gameUtil.player.DemeterPlayer;
import util.Position;

public class AddSoldierTest {
    ConqueringPlayer player;
    AddSoldier action;
    @BeforeEach
    public void before() {
        player = new DemeterPlayer("Alice",null);
        action = new AddSoldier("addSoldier", null);
    }

    @Test
    public void goodCreationTestsaddSoldier(){
        assertEquals("addSoldier", action.getName());
    }

    @Test
    public void testCanExecute() throws Exception {
        assertFalse(action.canExecute(player));
        player.addItem(Soldier.INSTANCE, 1);
        assertFalse(action.canExecute(player));
        player.conquer(Farm.INSTANCE, new Position(0, 1),null);
        assertFalse(action.canExecute(player));
        player.conquer(Army.INSTANCE, new Position(0, 0),null);
        assertTrue(action.canExecute(player));    
    }
}
