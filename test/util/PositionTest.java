package util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PositionTest {

    @Test
    public void testConstructorAndGetters() {
        Position position = new Position(3, 5);

        // Check if x and y coordinates are correctly assigned
        assertEquals(3, position.getX(), "X coordinate should be 3");
        assertEquals(5, position.getY(), "Y coordinate should be 5");
    }

    @Test
    public void testEquals() {
        Position position1 = new Position(2, 4);
        Position position2 = new Position(2, 4);
        Position position3 = new Position(3, 5);
        
        // Test equal positions
        assertTrue(position1.equals(position2), "Positions with the same coordinates should be equal");
        
        // Test different positions
        assertFalse(position1.equals(position3), "Positions with different coordinates should not be equal");
        
        // Test with null
        assertFalse(position1.equals(null), "Position should not be equal to null");
        
        // Test with a non-Position object
        assertFalse(position1.equals("Some String"), "Position should not be equal to a non-Position object");
    }
}