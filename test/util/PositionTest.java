package util;


import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;



public class PositionTest {
    
    @Test 
    public void goodCreation(){
        Position p = new Position(2,3);
        assertSame(2,p.getX());
        assertSame(3,p.getY());
    }

    @Test
    public void EquelsTest(){
        Position p1 = new Position(5,6);
        Position p2 = new Position(5,6);
        Position p3 = new Position(4,5);
        assertTrue(p1.equals(p2));
        assertFalse(p2.equals(p3));
    }
}
