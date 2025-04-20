package action.builder;

import gameUtil.biome.Forest;
import gameUtil.biome.Sea;
import gameUtil.building.AgrHolding;
import gameUtil.building.Building;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.Wood;
import gameUtil.item.Wheat;
import gameUtil.player.AresPlayer;
import map.GameMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Board;
import util.Cell;
import util.InvalidPositionException;
import util.Position;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class AgrHoldingBuilderTest {

    private AgrHoldingBuilder agrHoldingBuilder;
    private AresPlayer aresPlayer;
    private Board board;

    @BeforeEach
    public void setUp() {
        GameMap map = new GameMap(5, 5);
        board = map.getBoard();

        aresPlayer = new AresPlayer("Testeur", null);
        aresPlayer.addItem(Wood.INSTANCE, 5);
        aresPlayer.addItem(Wheat.INSTANCE, 5);

        EntitiesCost<Building> entitiesCost = new EntitiesCost<>();
        Cost agrHoldingCost = new Cost(Map.of(Wood.INSTANCE, 2, Wheat.INSTANCE, 2));
        entitiesCost.addCost(AgrHolding.INSTANCE, agrHoldingCost);

        agrHoldingBuilder = new AgrHoldingBuilder(entitiesCost, null); // pas de restriction
    }

    @Test
    public void testCanExecute() {
        assertTrue(agrHoldingBuilder.canExecute(board, aresPlayer), "Le joueur devrait pouvoir construire une exploitation agricole avec les ressources requises");
        aresPlayer.removeItem(Wood.INSTANCE, 5);
        assertFalse(agrHoldingBuilder.canExecute(board, aresPlayer), "Le joueur ne devrait pas pouvoir construire sans ressources");
    }

    @Test
    public void testIsValidPosition() throws InvalidPositionException {
        Board smallBoard = new Board(1, 2);
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(0, 1);
        smallBoard.putCellAt(pos1, new Cell(Sea.INSTANCE));
        smallBoard.putCellAt(pos2, new Cell(Forest.INSTANCE));
        assertFalse(agrHoldingBuilder.isValidPosition(smallBoard, pos1), "Impossible de construire sur la mer");
        assertTrue(agrHoldingBuilder.isValidPosition(smallBoard, pos2), "Devrait pouvoir construire sur une forêt vide");
    }

    @Test
    public void testHasValidBuildableTile() throws InvalidPositionException {
        assertTrue(agrHoldingBuilder.hasValidBuildableTile(board));
        Board seaBoard = new Board(3, 3);
        Cell seaCell = new Cell(Sea.INSTANCE);
        for (int i = 0; i < seaBoard.getXAxis(); i++) {
            for (int j = 0; j < seaBoard.getYAxis(); j++) {
                seaBoard.putCellAt(new Position(i, j), seaCell);
            }
        }
        assertFalse(agrHoldingBuilder.hasValidBuildableTile(seaBoard), "Toutes les cases sont de la mer donc aucune construction possible");
    }

    @Test
    public void testReferenceEntity() {
        Building building = agrHoldingBuilder.referenceEntity();
        assertNotNull(building);
        assertInstanceOf(AgrHolding.class, building, "L'entité de référence devrait être une AgrHolding");
    }

    @Test
    public void testCreateInstance() {
        Building building = agrHoldingBuilder.createInstance(aresPlayer);
        assertNotNull(building);
        assertEquals(AgrHolding.class, building.getClass());
    }
}
