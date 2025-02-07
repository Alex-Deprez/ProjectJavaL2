package gameUtil.biome;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import gameUtil.item.*;
import util.*;

public class BiomeTest {

    @Test
    public void testGetBiomeAttributes() {
        // Check SEA
        assertEquals("Sea", Sea.INSTANCE.getName(), "SEA should have name : Sea");
        assertEquals(null, Sea.INSTANCE.getResource(), "SEA should have NONE resource");
        assertEquals(ConsoleColor.BLUE_BG, Sea.INSTANCE.getBgColor(), "SEA should have blue background color");

        // Check FOREST
        assertEquals("Forest", Forest.INSTANCE.getName(), "FOREST should have name : Forest");
        assertEquals(Wood.INSTANCE, Forest.INSTANCE.getResource(), "FOREST should have WOOD resource");
        assertEquals(ConsoleColor.GREEN_BG, Forest.INSTANCE.getBgColor(), "FOREST should have ? background color");

        // Check PASTURAGE
        assertEquals("Pasturage", Pasturage.INSTANCE.getName(), "PASTURAGE should have name : Pasturage");
        assertEquals(Sheep.INSTANCE, Pasturage.INSTANCE.getResource(), "PASTURAGE should have SHEEP resource");
        assertEquals(ConsoleColor.GREEN_BG_BRIGHT, Pasturage.INSTANCE.getBgColor(), "PASTURAGE should have bright green background color");

        // Check AGR_FIELD
        assertEquals("Agricultural Field", AgrField.INSTANCE.getName(), "AGR_FIELD should have name : Agricultural Field");
        assertEquals(Wheat.INSTANCE, AgrField.INSTANCE.getResource(), "AGR_FIELD should have WHEAT resource");
        assertEquals(ConsoleColor.YELLOW_BG_BRIGHT, AgrField.INSTANCE.getBgColor(), "AGR_FIELD should have bright yellow background color");

        // Check MOUNTAIN
        assertEquals("Mountain", Mountain.INSTANCE.getName(), "MOUNTAIN should have name : Mountain");
        assertEquals(Ore.INSTANCE, Mountain.INSTANCE.getResource(), "MOUNTAIN should have ORE resource");
        assertEquals(ConsoleColor.YELLOW_BG, Mountain.INSTANCE.getBgColor(), "MOUNTAIN should have yellow background color");
    }

    @Test
    public void testToString() {
        assertEquals(""+Sea.INSTANCE, "Sea biome");
        assertEquals(""+Forest.INSTANCE, "Forest biome");
        assertEquals(""+Pasturage.INSTANCE, "Pasturage biome");
        assertEquals(""+AgrField.INSTANCE, "Agricultural Field biome");
        assertEquals(""+Mountain.INSTANCE, "Mountain biome");
    }
}