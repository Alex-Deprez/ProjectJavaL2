package util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DirectionTest {

    @Test
    public void testDirectionCoordinates() {
        // Check N (North)
        assertEquals(0, Direction.N.getDeltaX(), "N should have deltaX of 0");
        assertEquals(-1, Direction.N.getDeltaY(), "N should have deltaY of -1");

        // Check S (South)
        assertEquals(0, Direction.S.getDeltaX(), "S should have deltaX of 0");
        assertEquals(1, Direction.S.getDeltaY(), "S should have deltaY of 1");

        // Check O (West)
        assertEquals(-1, Direction.W.getDeltaX(), "W should have deltaX of -1");
        assertEquals(0, Direction.W.getDeltaY(), "W should have deltaY of 0");

        // Check E (East)
        assertEquals(1, Direction.E.getDeltaX(), "E should have deltaX of 1");
        assertEquals(0, Direction.E.getDeltaY(), "E should have deltaY of 0");
    }

    @Test
    public void testDirectionValuesOrder() {
        Direction[] directions = Direction.values();
        assertEquals(4, directions.length, "There should be exactly 4 directions");

        // Verify each enum value in the expected order
        assertEquals(Direction.N, directions[0], "First direction should be N");
        assertEquals(Direction.S, directions[1], "Second direction should be S");
        assertEquals(Direction.W, directions[2], "Third direction should be W");
        assertEquals(Direction.E, directions[3], "Fourth direction should be E");
    }
}