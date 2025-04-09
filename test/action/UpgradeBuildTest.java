package action;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.building.*;
import util.*;
import gameUtil.player.ConqueringPlayer;
import gameUtil.player.DemeterPlayer;

import java.util.ArrayList;
import java.util.List;

public class UpgradeBuildTest {
    ConqueringPlayer player;
    UpgradeBuilding up;;
    @BeforeEach
    public void before() {
        EntitiesCost<Building> costOfUpgrades = new EntitiesCost<Building>();
        costOfUpgrades.addCost(ArmyCamp.INSTANCE, new Cost(ADRequirements.ARMY_CAMP.get()));
        costOfUpgrades.addCost(AgrHolding.INSTANCE, new Cost(ADRequirements.AGR_HOLDING.get()));


        player = new DemeterPlayer("Alice",null);
        up = new UpgradeBuilding("Buy",null, costOfUpgrades,new ArrayList<>(List.of(Farm.INSTANCE,Army.INSTANCE)));
    }

    @Test
    public void goodCreationTestsBuy(){
        assertEquals("Buy",up.getName());
    }

    @Test
    public void testCanExecute() throws Exception {
        assertFalse(up.canExecute(player));
        player.addConqueredPosition(Army.INSTANCE, new Position(0,0));
        
        assertTrue(up.canExecute(player));
    }
}
