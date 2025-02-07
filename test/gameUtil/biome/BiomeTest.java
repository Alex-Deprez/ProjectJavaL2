package gameUtil.biome;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import gameUtil.resource.*;
import util.*;

public class BiomeTest {

    @Test
    public void testGetBiomeAttributes() {
        // Check SEA
        assertEquals("Sea", Sea.SEA.getName(), "SEA should have name : Sea");
        assertEquals(null, Sea.SEA.getResource(), "SEA should have NONE resource");
        assertEquals(ConsoleColor.BLUE_BG, Sea.SEA.getBgColor(), "SEA should have blue background color");

        // Check FOREST
        assertEquals("Forest", Forest.FOREST.getName(), "FOREST should have name : Forest");
        assertEquals(Wood.WOOD, Forest.FOREST.getResource(), "FOREST should have WOOD resource");
        assertEquals(ConsoleColor.GREEN_BG, Forest.FOREST.getBgColor(), "FOREST should have ? background color");

        // Check PASTURAGE
        assertEquals("Pasturage", Pasturage.PASTURAGE.getName(), "PASTURAGE should have name : Pasturage");
        assertEquals(Sheep.SHEEP, Pasturage.PASTURAGE.getResource(), "PASTURAGE should have SHEEP resource");
        assertEquals(ConsoleColor.GREEN_BG_BRIGHT, Pasturage.PASTURAGE.getBgColor(), "PASTURAGE should have bright green background color");

        // Check AGR_FIELD
        assertEquals("Agricultural Field", AgrField.AGR_FIELD.getName(), "AGR_FIELD should have name : Agricultural Field");
        assertEquals(Wheat.WHEAT, AgrField.AGR_FIELD.getResource(), "AGR_FIELD should have WHEAT resource");
        assertEquals(ConsoleColor.YELLOW_BG_BRIGHT, AgrField.AGR_FIELD.getBgColor(), "AGR_FIELD should have bright yellow background color");

        // Check MOUNTAIN
        assertEquals("Mountain", Mountain.MOUNTAIN.getName(), "MOUNTAIN should have name : Mountain");
        assertEquals(Ore.ORE, Mountain.MOUNTAIN.getResource(), "MOUNTAIN should have ORE resource");
        assertEquals(ConsoleColor.YELLOW_BG, Mountain.MOUNTAIN.getBgColor(), "MOUNTAIN should have yellow background color");
    }

    @Test
    public void testToString() {
        assertEquals(""+Sea.SEA, "Sea biome");
        assertEquals(""+Forest.FOREST, "Forest biome");
        assertEquals(""+Pasturage.PASTURAGE, "Pasturage biome");
        assertEquals(""+AgrField.AGR_FIELD, "Agricultural Field biome");
        assertEquals(""+Mountain.MOUNTAIN, "Mountain biome");
    }
}