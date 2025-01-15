package util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CellTest {

	private Cell t1;
	private Cell t2;
	private Position p1;
    
	@BeforeEach
	public void before() {
		this.t1 = new Cell(new Position(5,2),Biome.SEA);
		this.t2 = new Cell(new Position(6,2),Biome.FOREST);
		this.p1 = new Position(5,2);
	}

	@Test
	public void testGetPosition() {
		assertEquals(this.p1,this.t1.getPosition());
		assertFalse(this.p1.equals(this.t2.getPosition()));
	}
	@Test
	public void testGetBiomes() {
		assertEquals(this.t1.getBiome(),Biome.SEA);
		assertEquals(this.t2.getBiome(),Biome.FOREST);
	}
}
