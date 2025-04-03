package gameUtil.cost;

import gameUtil.building.*;
import gameUtil.item.*;
import gameUtil.player.AresPlayer;
import gameUtil.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.NonExistentEntityException;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;

// FIXME all
public class EntitiesCostTest {
    EntitiesCost<Building> buildingsCost;
    Farm farm;
    Cost map;
    Player player1;
    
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

}
