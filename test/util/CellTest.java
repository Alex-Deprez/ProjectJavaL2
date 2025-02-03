package util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import gameUtil.biome.*;

public class CellTest {

	private Cell t1;
	private Cell t2;
	private Position p1;
    
	@BeforeEach
	public void before() {
		this.t1 = new Cell(Biome.SEA);
		this.t2 = new Cell(Biome.FOREST);
	}

	@Test
	public void TestGetBatiment() {
		// TODO
	}

	@Test
	public void testGetBiomes() {
		assertEquals(this.t1.getBiome(),Biome.SEA);
		assertEquals(this.t2.getBiome(),Biome.FOREST);
	}
}
