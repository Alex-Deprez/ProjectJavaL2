package util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CreateMapTest {

    private Board board;
    private Position pos;

    @BeforeEach
    public void before(){
        this.board = new Board(13,2);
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
        for (int row = 0; row < this.board.getYAxis(); row++){
            for (int col = 0; col < this.board.getXAxis(); col++){
                if (this.board.getGrid()[row][col].getBiome() == Biome.SEA){
                    nbSea++;
                }

            }
        }
        // mettre un if % (this.board.getXAxis() * this.board.getYAxis()) / 3))) ajout 1 à (this.board.getXAxis() * this.board.getYAxis()) / 3)));

        assertEquals(nbSea,((this.board.getXAxis() * this.board.getYAxis()) - ((this.board.getXAxis() * this.board.getYAxis()) / 3)));


    }
}