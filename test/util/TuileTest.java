package util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TuileTest {

	private Tuile t1;
	private Tuile t2;
	private Position p1;
    
	@BeforeEach
	public void before() {
		this.t1 = new Tuile(new Position(5,2));
		this.t2 = new Tuile(new Position(6,2),Biomes.FOREST);
		this.p1 = new Position(5,2);
	}

	@Test
	public void testGetPosition() {
		assertEquals(this.p1,this.t1.getPosition());
		assertFalse(this.p1.equals(this.t2.getPosition()));
	}
	@Test
	public void testGetBiomes() {
		assertEquals(this.t1.getBiome(),Biomes.SEA);
		assertEquals(this.t2.getBiome(),Biomes.FOREST);
	}
}
