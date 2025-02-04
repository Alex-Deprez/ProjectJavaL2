package gameUtil.resource;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ResourceTest{

    @Test
    public void goodOrderValuesResourcesTest(){
        Resource[] resources = Resource.values();
        assertEquals(6, resources.length, "There is initially a total of 6 types of resources");

        // Verify each enum value in the expected order
        assertEquals(Resource.NONE, resources[0], "First resource should be nothing");
        assertEquals(Resource.WOOD, resources[1], "Second resource should be wood");
        assertEquals(Resource.SHEEP, resources[2], "Third resource should be sheep");
        assertEquals(Resource.WHEAT, resources[3], "Fourth resource should be wheat");
        assertEquals(Resource.ORE, resources[4], "Fifth resource should be ore");
        assertEquals(Resource.THIEF, resources[5], "Fifth resource should be thief");
    }
}