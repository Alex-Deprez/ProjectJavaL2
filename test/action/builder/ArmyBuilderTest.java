package action.builder;

import gameUtil.biome.Forest;
import gameUtil.biome.Sea;
import gameUtil.building.Army;
import gameUtil.building.Building;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.Ore;
import gameUtil.item.Wood;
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

public class ArmyBuilderTest {

    private ArmyBuilder armyBuilder;
    private AresPlayer aresPlayer;
    private Board board;

    @BeforeEach
    public void setUp() {
        GameMap map = new GameMap(5, 5);
        board = map.getBoard();

        aresPlayer = new AresPlayer("Testeur", null);
        aresPlayer.addItem(Wood.INSTANCE, 5);
        aresPlayer.addItem(Ore.INSTANCE, 5);

        EntitiesCost<Building> entitiesCost = new EntitiesCost<>();
        Cost armyCost = new Cost(Map.of(Wood.INSTANCE, 2, Ore.INSTANCE, 2));
        entitiesCost.addCost(Army.INSTANCE, armyCost);

        armyBuilder = new ArmyBuilder(entitiesCost, null); // pas de restriction pour l'instant
    }

    @Test
    public void testCanExecute() {
        assertTrue(armyBuilder.canExecute(board, aresPlayer), "Le joueur devrait pouvoir construire une armée avec les ressources requises");
        aresPlayer.removeItem(Wood.INSTANCE, 5);
        assertFalse(armyBuilder.canExecute(board, aresPlayer), "Le joueur ne devrait pas pouvoir construire une armée sans ressources");
    }


    @Test
    public void testIsValidPosition() throws InvalidPositionException {
        Board smallBoard = new Board(1, 2);
        Position pos = new Position(0, 0);
        Position pos2 = new Position(0, 1);
        smallBoard.putCellAt(pos, new Cell(Sea.INSTANCE));
        smallBoard.putCellAt(pos2, new Cell(Forest.INSTANCE));
        assertFalse(armyBuilder.isValidPosition(smallBoard, pos), "Impossible de construire sur la mer");
        assertTrue(armyBuilder.isValidPosition(smallBoard, pos2), "Devrait pouvoir construire sur une forêt vide");
    }

    @Test
    public void testHasValidBuildableTile() throws InvalidPositionException {
        assertTrue(armyBuilder.hasValidBuildableTile(board));
        Board seaBoard = new Board(3, 3);
        Cell seaCell = new Cell(Sea.INSTANCE);
        for (int i = 0; i < seaBoard.getXAxis(); i++) {
            for (int j = 0; j < seaBoard.getYAxis(); j++) {
                seaBoard.putCellAt(new Position(i, j), seaCell);
            }
        }
        assertFalse(armyBuilder.hasValidBuildableTile(seaBoard), "Aucune case valide sur la mer");
    }

    @Test
    public void testReferenceEntity() {
        Building building = armyBuilder.referenceEntity();
        assertNotNull(building);
        assertInstanceOf(Army.class, building, "L'instance créée doit être une Armée");
    }
}
