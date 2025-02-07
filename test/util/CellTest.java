package util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import gameUtil.biome.*;

public class CellTest {

	private Cell t1;
	private Cell t2;
	private Cell t3;
	
	@BeforeEach
	public void before() {
		t1 = new Cell();
		t2 = new Cell(Sea.INSTANCE);
		t3 = new Cell(Forest.INSTANCE);
	}

	@Test
	public void TestGetter() {
		assertEquals(t1.getBuilding(),null);
		assertEquals(t2.getBuilding(),null);
		assertEquals(t3.getBuilding(),null);

		assertEquals(t1.getBiome(),null);
		assertEquals(t2.getBiome(),Sea.INSTANCE);
		assertEquals(t3.getBiome(),Forest.INSTANCE);
	}

	@Test
	public void TestSetter() {
		t1.setBiome(Mountain.INSTANCE);
		assertEquals(t1.getBiome(),Mountain.INSTANCE);
	}

	@Test
	public void testFieldIsEmpty() {
		assertEquals(t1.fieldIsEmpty(),true);
		assertEquals(t2.fieldIsEmpty(),true);
		assertEquals(t3.fieldIsEmpty(),true);
	}

	@Test
    public void testToString() {
        assertEquals(""+t1, "");
        assertEquals(""+t2, "Sea biome");
        assertEquals(""+t3, "Forest biome");
    }
}
