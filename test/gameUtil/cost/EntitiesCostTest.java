package gameUtil.cost;

import gameUtil.building.*;
import gameUtil.item.*;
import gameUtil.cost.EntitiesCost;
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
    EntitiesCost buildingsCost;
    Farm farm;
    HashMap<Item,Integer> map;
    Player player1;
    @BeforeEach
    void setUp() {
        buildingsCost = new EntitiesCost();
        map =  new HashMap<>(Map.ofEntries(
                Map.entry(Wood.INSTANCE, 5),
                Map.entry(Ore.INSTANCE, 3)
        ));
        player1 = new AresPlayer("Timo");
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
    public void testStringBuildingCost() throws NonExistentEntityException {
        buildingsCost.addCost(farm,new Cost());
        assertEquals("Ce bâtiment ne nécessite pas de ressource",buildingsCost.stringCost(farm));
        buildingsCost.addCost(farm,map);
        assertEquals("Pour poser ce bâtiment il faut :\n5 Wood\n3 Ore",buildingsCost.stringCost(farm));
    }

    @Test
    public void testStringBuildingCostNonexistentBuilding()  {
        assertThrows(NonExistentEntityException.class,()->buildingsCost.stringCost(farm));
    }

}
