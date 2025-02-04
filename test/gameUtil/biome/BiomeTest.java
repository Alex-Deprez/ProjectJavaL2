package gameUtil.biome;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import gameUtil.resource.*;
import util.*;

public class BiomeTest {

    @Test
    public void testGetBiomeAttributes() {
        // Check SEA
        assertEquals("Sea", Biome.SEA.getName(), "? SEA should have name : Sea");
        assertEquals(Resource.NONE, Biome.SEA.getResource(), "SEA should have NONE resource");
        assertEquals(ConsoleColor.BLUE_BG, Biome.SEA.getBgColor(), "SEA should have blue background color");

        // Check FOREST
        assertEquals("Forest", Biome.FOREST.getName(), "FOREST should have name : Forest");
        assertEquals(Resource.WOOD, Biome.FOREST.getResource(), "FOREST should have WOOD resource");
        assertEquals(ConsoleColor.GREEN_BG, Biome.FOREST.getBgColor(), "FOREST should have ? background color");

        // Check PASTURAGE
        assertEquals("Pasturage", Biome.PASTURAGE.getName(), "PASTURAGE should have name : Pasturage");
        assertEquals(Resource.SHEEP, Biome.PASTURAGE.getResource(), "PASTURAGE should have SHEEP resource");
        assertEquals(ConsoleColor.GREEN_BG_BRIGHT, Biome.PASTURAGE.getBgColor(), "PASTURAGE should have bright green background color");

        // Check AGR_FIELD
        assertEquals("Agricultural Field", Biome.AGR_FIELD.getName(), "AGR_FIELD should have name : Agricultural Field");
        assertEquals(Resource.WHEAT, Biome.AGR_FIELD.getResource(), "AGR_FIELD should have WHEAT resource");
        assertEquals(ConsoleColor.YELLOW_BG_BRIGHT, Biome.AGR_FIELD.getBgColor(), "AGR_FIELD should have bright yellow background color");

        // Check MOUNTAIN
        assertEquals("Mountain", Biome.MOUNTAIN.getName(), "MOUNTAIN should have name : Mountain");
        assertEquals(Resource.ORE, Biome.MOUNTAIN.getResource(), "MOUNTAIN should have ORE resource");
        assertEquals(ConsoleColor.YELLOW_BG, Biome.MOUNTAIN.getBgColor(), "MOUNTAIN should have yellow background color");
    }

    @Test
    public void testDirectionValuesOrder() {
        Biome[] biomes = Biome.values();
        assertEquals(5, biomes.length, "There should be exactly 5 biomes");

        // Verify each enum value in the expected order
        assertEquals(Biome.SEA, biomes[0], "First biome should be the sea");
        assertEquals(Biome.FOREST, biomes[1], "Second biome should be the forest");
        assertEquals(Biome.PASTURAGE, biomes[2], "Third biome should be the pasturage");
        assertEquals(Biome.AGR_FIELD, biomes[3], "Fourth biome should be the agricultural field");
        assertEquals(Biome.MOUNTAIN, biomes[4], "Fifth biome should be the mountain");
    }

    @Test
    public void testToString() {
        assertEquals(""+Biome.SEA, "Sea biome");
        assertEquals(""+Biome.FOREST, "Forest biome");
        assertEquals(""+Biome.PASTURAGE, "Pasturage biome");
        assertEquals(""+Biome.AGR_FIELD, "Agricultural Field biome");
        assertEquals(""+Biome.MOUNTAIN, "Mountain biome");
    }
}