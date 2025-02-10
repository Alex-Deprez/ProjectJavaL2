package gameUtil.item;


import gameUtil.building.*;
import gameUtil.player.AresPlayer;
import gameUtil.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.NonExistentBuildingException;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class BuildingsCostTest {
    BuildingsCost buildingsCost;
    Farm farm;
    HashMap<Item,Integer> map;
    Player player1;
    @BeforeEach
    void setUp() {
        this.buildingsCost = new BuildingsCost();
        this.map =  new HashMap<>(Map.ofEntries(
                Map.entry(Wood.INSTANCE, 5),
                Map.entry(Ore.INSTANCE, 3)
        ));
        this.player1 = new AresPlayer("Timo");
        this.farm = new Farm(player1);
    }
    @Test
    public void testAddCost() {
        assertTrue(this.buildingsCost.getTableCost().isEmpty());
        this.buildingsCost.addCost(this.farm,this.map);
        assertFalse(this.buildingsCost.getTableCost().isEmpty());
        assertTrue(this.buildingsCost.getTableCost().containsKey(this.farm));
        assertEquals(this.map,this.buildingsCost.getTableCost().get(this.farm));
        Army army = new Army(player1);
        this.buildingsCost.addCost(army,null);
        assertEquals(this.map,this.buildingsCost.getTableCost().get(this.farm));
    }


    @Test
    public void testGetTableCost() {
        HashMap<Building, HashMap<Item,Integer>> tableCost = new HashMap<>();
        assertEquals(this.buildingsCost.getTableCost(),tableCost);
        buildingsCost.addCost(this.farm,this.map);
        assertFalse(this.buildingsCost.getTableCost().equals(tableCost));
    }

    @Test
    public void testGetCost() {
        assertEquals(null,this.buildingsCost.getCost(this.farm));
        buildingsCost.addCost(this.farm,this.map);
        assertEquals(this.buildingsCost.getCost(this.farm),this.map);
    }

    @Test
    public void testStringBuildingCost() throws NonExistentBuildingException {
        buildingsCost.addCost(this.farm,new HashMap<>());
        assertEquals("Ce bâtiment ne nécessite pas de ressource",this.buildingsCost.stringBuildingCost(this.farm));
        buildingsCost.addCost(this.farm,this.map);
        assertEquals("Pour poser ce bâtiment il faut :\n5 Wood\n3 Ore",this.buildingsCost.stringBuildingCost(this.farm));
    }

    @Test
    public void testStringBuildingCostNonexistentBuilding()  {
        assertThrows(NonExistentBuildingException.class,()->buildingsCost.stringBuildingCost(this.farm));
    }

}
