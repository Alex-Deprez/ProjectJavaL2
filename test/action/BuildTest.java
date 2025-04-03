package action;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

import org.junit.Before;
import org.junit.Test;



import gameUtil.building.*;
import gameUtil.cost.*;
import gameUtil.item.*;
import gameUtil.player.ConqueringPlayer;
import gameUtil.player.DemeterPlayer;
import map.CreateMap;
import util.Board;

public class BuildTest {
    private Build b;
    private ConqueringPlayer player;
    
    @Before
    public void before(){
        CreateMap map = new CreateMap();
        Board board = new Board(30 , 30);
        try {
            map.generateMap(board);
            assertNotNull("Board should be initialized after map generation", board);
        } catch (Exception e) {
            System.out.println("Erreur de creation de map: " + e.getMessage());
        }
        
        ArrayList<Building> buildings = new ArrayList<Building>(Arrays.asList(Harbor.INSTANCE, Army.INSTANCE,Farm.INSTANCE));

        EntitiesCost<Building> cost = new EntitiesCost<Building>();
        cost.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        cost.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));
        cost.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));


        b = new Build("Build",board,buildings,cost);
        player = new DemeterPlayer(null);
    }

    @Test
    public void goodCreationTests(){
        assertEquals("Build", b.getName());
    }

    @Test
    public void buildingCanBeBuildTest(){
        assertTrue(b.buildingCanBeBuild(player).size() ==0);
        for(Map.Entry<Item, Integer> entry : ADRequirements.ARMY.get().entrySet()){
            player.addItem(entry.getKey(), entry.getValue());
        }
        assertTrue(b.buildingCanBeBuild(player).size() >0);
    }

    @Test
    public void canExecuteTest(){
        assertFalse(b.canExecute(player));
        for(Map.Entry<Item, Integer> entry : ADRequirements.ARMY.get().entrySet()){
            player.addItem(entry.getKey(), entry.getValue());
        }
        player.SetHaveHarbord(true);
        assertTrue(b.canExecute(player));


    }

}
