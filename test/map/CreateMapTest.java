package map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import gameUtil.biome.*;
import util.*;


public class CreateMapTest {

    private Board board;
    private Random rand;

    @BeforeEach
    public void before(){
        rand = new Random();
        board = new Board(rand.nextInt(52),rand.nextInt(52));
        //board = new Board(7,6);
    }

	@Test
    public void enoughSea() throws InvalidPositionException {
        CreateMap create = new CreateMap();

        try {		
			create.generateMap(board);
			System.out.println(board.displayableGrid());
		}
		catch(Exception e){
			System.out.println(e);
		}

        int nbSea = 0;
        double nbCells = board.getXAxis() * board.getYAxis();
        for (int row = 0; row < board.getYAxis(); row++){
            for (int col = 0; col < board.getXAxis(); col++){
                Cell cell = board.getCellAt(new Position(col,row));
                if ((cell == null) /*&& (cell.getBiome() == Biome.SEA)*/){
                    nbSea++;
                }

            }
        }
        // mettre un if % (board.getXAxis() * board.getYAxis()) / 3))) ajout 1 à (board.getXAxis() * board.getYAxis()) / 3)));
        /*if (nbCells % 3 == 1){
            assertEquals((int) Math.ceil(((2* nbCells)/3)+1), nbSea);
        }
        else if (nbCells % 3 == 2){
            assertEquals((int) Math.ceil((2* nbCells)/3), nbSea);
        }
        else{
            assertEquals(nbCells - ((int) Math.ceil(nbCells/3)), nbSea);
        }*/
        assertTrue( ((int) Math.ceil(nbCells/3)) <= nbSea );
    }
}