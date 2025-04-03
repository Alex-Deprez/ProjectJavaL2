package action;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

import gameUtil.item.Ore;
import gameUtil.item.Sheep;
import gameUtil.item.Wheat;
import gameUtil.item.Wood;
import gameUtil.player.*;

public class ExchangeTest {
    ConqueringPlayer player;
    Exchange exchange;
    @BeforeEach
    public void before() {
        player = new DemeterPlayer("Alice",null);
        exchange = new Exchange("Exchange", null,  new ArrayList<>(Arrays.asList(Wood.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE, Wheat.INSTANCE)));
    }

    @Test
    public void goodCreationTestsExchange(){
        assertEquals("Exchange", exchange.getName());
    }

    @Test
    public void testCanExecute() throws Exception {
        assertFalse(exchange.canExecute(player));
        player.addItem(Ore.INSTANCE, 1);
        assertFalse(exchange.canExecute(player));
        player.addItem(Ore.INSTANCE, 2);
        assertTrue(exchange.canExecute(player));
    
    }
}
