package util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import gameUtil.biome.*;


public class BoardTest{


    private Board board;
	private Cell cell;
	private Position pos1;
    private Position pos2;
    private Position pos3;


    @BeforeEach
    public void before(){
        this.board = new Board(8,5);
        this.pos1 = new Position(2,4);
        this.pos2 = new Position(9,1);
        this.pos3 = new Position(2,5);
        this.cell = new Cell(Biome.FOREST);
    }

    @Test
    public void goodCreation(){
        assertSame(5, board.getYAxis());
        assertSame(8, board.getXAxis());
        assertSame(board.getGrid().length,5);
        assertSame(board.getGrid()[0].length,8);


    }

    

    @Test
    public void isInGridPositionTest() throws InvalidPositionException{
        assertTrue(board.isInGrid(pos1));
        assertFalse(board.isInGrid(pos2));
        assertFalse(board.isInGrid(pos3));
    }


    @Test 
    public void isEmptyPositionTest() throws InvalidPositionException{
        assertTrue(board.isEmpty(pos1));
        board.getGrid()[pos1.getY()][pos1.getX()] = cell ;
        assertFalse(board.isEmpty(pos1));
        assertThrows(InvalidPositionException.class,()-> board.isEmpty(pos2));
        assertThrows(InvalidPositionException.class,()-> board.isEmpty(pos3));

    }

    @Test
    public void isPut() throws InvalidPositionException{
        assertTrue(board.getGrid()[pos1.getY()][pos1.getX()] == null);
        board.putCellAt(pos1,cell);
        assertTrue(board.getGrid()[pos1.getY()][pos1.getX()] == cell);
        assertThrows(InvalidPositionException.class,()-> board.putCellAt(pos2,cell));
        assertThrows(InvalidPositionException.class,()-> board.putCellAt(pos3,cell));
    }





}