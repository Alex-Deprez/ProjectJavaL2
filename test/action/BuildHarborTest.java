package action;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import util.*;
import gameUtil.biome.*;



class BuildHarborTest {

    private Board board;
    private Cell cell;
    private Cell seaCell;

    @BeforeEach
    void setUp() {
        board = new Board(10 , 10);
        cell = new Cell();
        seaCell = new Cell();
        seaCell.setBiome(Sea.INSTANCE);
    }

    @Test
    void testCanPlaceAt_ValidPositionAdjacentToSea() throws Exception {
        Position position = new Position(2, 2);
        Position adjacentSeaPosition = new Position(2, 3);

        board.putCellAt(position, cell);
        board.putCellAt(adjacentSeaPosition, seaCell);
        cell.fieldIsEmpty();

        assertTrue(BuildHarbor.INSTANCE.canPlaceAt(board, position));
    }

    @Test
    void testCanPlaceAt_InvalidPositionNotAdjacentToSea() throws Exception {
        Position position = new Position(2, 2);
        Position adjacentPosition = new Position(2, 3);

        board.putCellAt(position, cell);
        board.putCellAt(adjacentPosition, new Cell());
        cell.fieldIsEmpty();

        assertFalse(BuildHarbor.INSTANCE.canPlaceAt(board, position));
    }

    @Test
    void testCanPlaceAt_PositionNotEmpty() throws Exception {
        Position position = new Position(2, 2);

        board.putCellAt(position, cell);
        cell.fieldIsEmpty();

        assertFalse(BuildHarbor.INSTANCE.canPlaceAt(board, position));
    }
}