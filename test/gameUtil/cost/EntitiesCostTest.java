package gameUtil.cost;

import gameUtil.building.*;
import gameUtil.item.*;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.NonExistentEntityException;
import util.NotEnougthItem;

import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;
import static org.junit.Assert.assertEquals;

public class EntitiesCostTest {
    EntitiesCost<Building> buildingsCost;
    Farm farm;
    Cost map;
    ConqueringPlayer player1;
    
    @BeforeEach
    void setUp() {
        buildingsCost = new EntitiesCost<Building>();
        map =  new Cost(new HashMap<>(Map.ofEntries(
                Map.entry(Wood.INSTANCE, 5),
                Map.entry(Ore.INSTANCE, 3)
        )));
        player1 = new AresPlayer("Timo",null);
        farm = new Farm(player1);
    }
    @Test
    public void testAddCost() {
        assertTrue(buildingsCost.getTableCost().isEmpty());
        buildingsCost.addCost(farm,map);
        assertFalse(buildingsCost.getTableCost().isEmpty());
        assertTrue(buildingsCost.getTableCost().containsKey(farm));
        assertEquals(map,buildingsCost.getTableCost().get(farm));
        Army army = new Army(player1);
        buildingsCost.addCost(army,null);
        assertEquals(map,buildingsCost.getTableCost().get(farm));
    }


    @Test
    public void testGetTableCost() {
        HashMap<Building, HashMap<Item,Integer>> tableCost = new HashMap<>();
        assertEquals(buildingsCost.getTableCost(),tableCost);
        buildingsCost.addCost(farm,map);
        assertFalse(buildingsCost.getTableCost().equals(tableCost));
    }

    @Test
    public void testGetCost() {
        assertEquals(null,buildingsCost.getCost(farm));
        buildingsCost.addCost(farm,map);
        assertEquals(buildingsCost.getCost(farm),map);
    }

    @Test
    public void testStringEntitiesCost() throws NonExistentEntityException {
        buildingsCost.addCost(farm,new Cost());
        assertTrue(buildingsCost.stringCost(farm).contains("Farm => (free)"));
        buildingsCost.addCost(farm,map);
        assertTrue(buildingsCost.stringCost(farm).contains("Ore:3")&& buildingsCost.stringCost(farm).contains("Wood:5"));
    }

    @Test
    public void testStringBuildingCostNonexistentBuilding()  {
        assertThrows(NonExistentEntityException.class,()->buildingsCost.stringCost(farm));
        buildingsCost.addCost(farm,new Cost());
        assertThrows(NonExistentEntityException.class,()->buildingsCost.stringCost(new Army(player1)));
    }

    @Test
    public void testAvailable() {
        assertFalse( buildingsCost.available(player1));
        buildingsCost.addCost(farm, map);
        player1.addItem(Wood.INSTANCE, 5);
        assertFalse( buildingsCost.available(player1));
        player1.addItem(Ore.INSTANCE, 3);
        assertTrue(buildingsCost.available( player1));
    }

    @Test
    public void testBuyEntity() throws NonExistentEntityException, NotEnougthItem {
        buildingsCost.addCost(farm, map);
        player1.addItem(Wood.INSTANCE, 5);
        player1.addItem(Ore.INSTANCE, 3);
        buildingsCost.buyEntity(player1, farm);
        assertEquals(0, (int) player1.getInventory().get(Wood.INSTANCE));
        assertEquals(0, (int) player1.getInventory().get(Ore.INSTANCE));
    }

    @Test
    public void testBuyEntityNonExistent() {
        assertThrows(NonExistentEntityException.class, () -> buildingsCost.buyEntity(player1, farm));
        buildingsCost.addCost(farm, map);
        player1.addItem(Wood.INSTANCE, 2); 
        player1.addItem(Ore.INSTANCE, 1);

        assertThrows(NotEnougthItem.class, () -> buildingsCost.buyEntity(player1, farm));    
    }

    

}
