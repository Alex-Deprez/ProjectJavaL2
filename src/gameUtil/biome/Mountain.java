package gameUtil.biome;

import gameUtil.resource.*;
import util.ConsoleColor;

/**
 * Represents a mountain biome, ore resource associated.
 */
public class Mountain extends Biome {

    public static final Mountain MOUNTAIN = new Mountain("Mountain", Ore.ORE, ConsoleColor.YELLOW_BG);

    private Mountain(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}