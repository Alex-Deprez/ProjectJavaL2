package action;

import action.builder.HarborBuilder;
import gameUtil.biome.Forest;
import gameUtil.biome.Sea;
import gameUtil.building.Building;
import gameUtil.building.Farm;
import gameUtil.building.Harbor;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.Wood;
import gameUtil.item.Ore;
import gameUtil.item.Wheat;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import map.CreateMap;
import util.Board;
import util.Cell;
import util.InvalidPositionException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class BuilderHarborTest {

    private ConqueringPlayer player;
    private Board board;
    private HarborBuilder harborBuilder;

    @BeforeEach
    public void setUp() {
        player = new AresPlayer("Testeur",null);
        player.addItem(Wood.INSTANCE, 10);
        player.addItem(Ore.INSTANCE, 5);
        player.addItem(Wheat.INSTANCE, 5);

        CreateMap create = new CreateMap();
        board = new Board(5, 5);
        try {
            create.generateMap(board);
        } catch (Exception e) {
            fail("Erreur lors de la génération de la carte");
        }

        Cost harborCost = new Cost(Map.of(Wood.INSTANCE, 2, Ore.INSTANCE, 2));
        Cost farmCost = new Cost(Map.of(Wood.INSTANCE, 3, Wheat.INSTANCE, 2));

        EntitiesCost<Building> entitiesCost = new EntitiesCost<>();
        entitiesCost.addCost(Harbor.INSTANCE, harborCost);
        entitiesCost.addCost(Farm.INSTANCE, farmCost);

        harborBuilder = new HarborBuilder(entitiesCost,null);
    }

    @Test
    public void testCanExecuteResource() {
        assertTrue(harborBuilder.canExecute(board, player), "Le joueur devrait pouvoir construire un port");
        player.removeItem(Wood.INSTANCE, 10);
        assertFalse(harborBuilder.canExecute(board, player), "Le joueur ne devrait pas pouvoir construire un port sans bois");
        player.addItem(Wood.INSTANCE, 10);
    }
    @Test
    public void testCanExecuteBoard() throws InvalidPositionException {
        Board board = new Board(1, 1);
        Position pos = new Position(0, 0);
        Position pos2 = new Position(1, 0);
        board.putCellAt(pos, new Cell(Sea.INSTANCE));
        assertFalse(harborBuilder.canExecute(board, player), "Le joueur ne devrait pas pouvoir construire un port sur cette board");
        board.putCellAt(pos, new Cell(Forest.INSTANCE));
        assertFalse(harborBuilder.canExecute(board, player), "Le joueur ne devrait pas pouvoir construire un port sur cette board");
        board = new Board(2, 1);
        board.putCellAt(pos,new Cell(Sea.INSTANCE));
        board.putCellAt(pos2,new Cell(Forest.INSTANCE));
        assertTrue(harborBuilder.canExecute(board,player),"Le joueur devrait pouvoir construire un port sur cette board");
        board.getCellAt(pos2).setBuilding(Harbor.INSTANCE);
        assertFalse(harborBuilder.canExecute(board, player), "Le joueur ne devrait pas pouvoir construire un port sur cette board");
    }
    @Test
    public void testIsValidPosition() throws InvalidPositionException {
        Board board = new Board(1, 2);
        Position pos = new Position(0, 0);
        Position pos2 = new Position(0, 1);
        board.putCellAt(pos,new Cell(Sea.INSTANCE));
        board.putCellAt(pos2,new Cell(Forest.INSTANCE));
        assertFalse(harborBuilder.isValidPosition(board, pos),"Le joueur ne devrait pas pouvoir construire un port en position 0 0");
        assertTrue(harborBuilder.isValidPosition(board, pos2),"Le joueur devrait pouvoir construire un port en position 0 1");
    }

    @Test
    public void testHasValidBuildableTile() throws InvalidPositionException {
        assertTrue(harborBuilder.hasValidBuildableTile(board));
        Board board2 = new Board(5, 5);
        Cell cell = new Cell(Sea.INSTANCE);
        for (int i = 0; i < board2.getXAxis(); i++) {
            for (int j = 0; j < board2.getYAxis(); j++) {
                Position testPos = new Position(i, j);
                board2.putCellAt(testPos,cell);
            }
        }
        assertFalse(harborBuilder.hasValidBuildableTile(board2));
    }
    @Test void testCreateInstance(){
        Building building =  harborBuilder.createInstance(player);
        assertNotNull(building);
        assertEquals(building, new Harbor(player));
    }
}
