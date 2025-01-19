package util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ResourceTest{


    @Test
    public void goodOrderValuesResourcesTest(){
        Resource[] resources = Resource.values();
        assertEquals(5, resources.length, "There is initially a total of 5 type of resources");

        // Verify each enum value in the expected order
        assertEquals(Resource.NONE, resources[0], "First biome should be the nothing");
        assertEquals(Resource.WOOD, resources[1], "Second biome should be the wood");
        assertEquals(Resource.SHEEP, resources[2], "Third biome should be the sheep");
        assertEquals(Resource.WHEAT, resources[3], "Fourth biome should be the wheat");
        assertEquals(Resource.ORE, resources[4], "Fifth biome should be the ore");
    }
}