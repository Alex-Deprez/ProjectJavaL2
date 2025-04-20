package action;

import gameUtil.building.Farm;
import gameUtil.item.Item;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;

import static org.junit.jupiter.api.Assertions.*;

public class HarvestTest {

    private ConqueringPlayer player;
    private GameMap map;
    private Harvest harvest;

    @BeforeEach
    public void setUp() throws Exception {
        map = new GameMap(5, 5);
        harvest = new Harvest("harvest", map);
        
        player = new AresPlayer("HarvestPlayer",null);

        String island = map.getIslands().keySet().iterator().next();
        Position pos = map.getIslands().get(island).getFirst();
        player.conquer(Farm.INSTANCE, pos, island);
        map.getBoard().getCellAt(pos).setBuilding(new Farm(player));
    }

    @Test
    public void testHarvestExecute() throws Exception {
        Item ressource = map.getBoard().getCellAt(
                player.getTerritory().get(Farm.INSTANCE).getFirst()
        ).getBiome().getResource();

        int quantityBefore = player.getInventory().getOrDefault(ressource, 0);

        harvest.execute(player);

        int quantityAfter = player.getInventory().get(ressource);
        assertTrue(quantityAfter > quantityBefore, "La ressource récoltée doit augmenter après la récolte.");
        assertEquals(player.getInventory().get(ressource), quantityAfter);
        harvest.execute(player);
        assertEquals(player.getInventory().get(ressource), quantityAfter * 2);
    }
}
