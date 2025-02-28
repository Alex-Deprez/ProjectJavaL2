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
        
        // Check E (East)
        assertEquals(1, Direction.E.getDeltaX(), "E should have deltaX of 1");
        assertEquals(0, Direction.E.getDeltaY(), "E should have deltaY of 0");
        
        // Check O (West)
        assertEquals(-1, Direction.W.getDeltaX(), "W should have deltaX of -1");
        assertEquals(0, Direction.W.getDeltaY(), "W should have deltaY of 0");
        
        // Check NW (North West)
        assertEquals(-1, Direction.NW.getDeltaX(), "NW should have deltaX of -1");
        assertEquals(-1, Direction.NW.getDeltaY(), "NW should have deltaY of -1");

        // Check SW (South West)
        assertEquals(-1, Direction.SW.getDeltaX(), "SW should have deltaX of -1");
        assertEquals(1, Direction.SW.getDeltaY(), "SW should have deltaY of 1");
        
        // Check NE (North East)
        assertEquals(1, Direction.NE.getDeltaX(), "NE should have deltaX of 1");
        assertEquals(-1, Direction.NE.getDeltaY(), "NE should have deltaY of -1");
        
        // Check SE (South East)
        assertEquals(1, Direction.SE.getDeltaX(), "SE should have deltaX of 1");
        assertEquals(1, Direction.SE.getDeltaY(), "SE should have deltaY of 1");

        
    }

    @Test
    public void testDirectionValuesOrder() {
        Direction[] directions = Direction.values();
        assertEquals(8, directions.length, "There should be exactly 8 directions");

        // Verify each enum value in the expected order
        assertEquals(Direction.N, directions[0], "First direction should be N");
        assertEquals(Direction.S, directions[1], "Second direction should be S");
        assertEquals(Direction.E, directions[2], "Third direction should be E");
        assertEquals(Direction.W, directions[3], "Fourth direction should be W");
        assertEquals(Direction.NW, directions[4], "Fourth direction should be NW");
        assertEquals(Direction.SW, directions[5], "Fifth direction should be SW");
        assertEquals(Direction.NE, directions[6], "Sixth direction should be NE");
        assertEquals(Direction.SE, directions[7], "Seventh direction should be SE");
    }
}