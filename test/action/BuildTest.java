package action;

import action.builder.Builder;
import action.builder.FarmBuilder;
import action.builder.HarborBuilder;
import gameUtil.building.Building;
import gameUtil.building.Farm;
import gameUtil.building.Harbor;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.Wood;
import gameUtil.item.Ore;
import gameUtil.item.Sheep;
import gameUtil.item.Wheat;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Board;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class BuildTest {

    private Build buildAction;
    private ConqueringPlayer player;

    private Board board;

    @BeforeEach
    public void setUp() {
        player = new AresPlayer("Testeur",null);
        player.addItem(Wood.INSTANCE, 10);
        player.addItem(Ore.INSTANCE, 5);
        player.addItem(Sheep.INSTANCE, 3);
        player.addItem(Wheat.INSTANCE, 7);


        GameMap map = new GameMap(5, 5);
        board = map.getBoard(); // taille raisonnable pour test


        Cost harborCost = new Cost(Map.of(Wood.INSTANCE, 2, Ore.INSTANCE, 2));
        Cost farmCost = new Cost(Map.of(Wood.INSTANCE, 3, Wheat.INSTANCE, 2));

        EntitiesCost<Building> entCost = new EntitiesCost<>();
        entCost.addCost(Harbor.INSTANCE, harborCost);
        entCost.addCost(Farm.INSTANCE, farmCost);


        HarborBuilder harborBuilder = new HarborBuilder(entCost,null);
        FarmBuilder farmBuilder = new FarmBuilder(entCost,null);
        List<Builder> builders = List.of(harborBuilder,farmBuilder);

        buildAction = new Build("build", map ,builders,true);
    }

    @Test
    public void testAvailableBuilders_WhenResourcesAreEnough() {
        List<Builder> available = buildAction.getAvailableBuilders(player, board);
        assertEquals(2, available.size(), "Le joueur devrait pouvoir construire les 2 bâtiments");
    }

    @Test
    public void testAvailableBuilders_WhenMissingResources() {
        player.removeItem(Wood.INSTANCE, 10); // plus de bois, donc aucun bâtiment ne peut être construit
        List<Builder> available = buildAction.getAvailableBuilders(player, board);
        assertTrue(available.isEmpty(), "Le joueur ne devrait plus pouvoir construire de bâtiment");
    }
    @Test
    public void testCanExecute() {
        assertTrue(buildAction.canExecute(player));
    }
}
