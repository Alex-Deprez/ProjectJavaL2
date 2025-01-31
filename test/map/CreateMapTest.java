package map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.*;
import java.util.*;
import gameUtil.biome.*;
import util.*;


public class CreateMapTest {

    private Board board;
    private Position pos;
    private Random r1;
    private Random r2;

    @BeforeEach
    public void before(){
        this.r1 = new Random();
        this.r2 = new Random();
        this.board = new Board(r1.nextInt(52),r2.nextInt(52));
        this.pos = new Position(0,0);
    }

	@Test
    public void enoughSea(){
        CreateMap create = new CreateMap();

        try {		
			create.generateMap(board);
			System.out.println(board.displayableGrid());
		}
		catch(Exception e){
			System.out.println(e);
		}

        int nbSea = 0;
        double lengthBoard = this.board.getXAxis() * this.board.getYAxis();
        for (int row = 0; row < this.board.getYAxis(); row++){
            for (int col = 0; col < this.board.getXAxis(); col++){
                if (this.board.getGrid()[row][col].getBiome() == Biome.SEA){
                    nbSea++;
                }

            }
        }
        // mettre un if % (this.board.getXAxis() * this.board.getYAxis()) / 3))) ajout 1 à (this.board.getXAxis() * this.board.getYAxis()) / 3)));
        if (lengthBoard % 3 == 1){
            assertEquals(nbSea, (int) (((2* lengthBoard)/3)+1));
        }
        else if (lengthBoard % 3 == 2){
            assertEquals(nbSea,(int) Math.ceil((2* lengthBoard)/3));
        }
        else{
            assertEquals(nbSea,lengthBoard - (lengthBoard/3));
        }
        


    }
}