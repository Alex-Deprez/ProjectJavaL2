package gameUtil.biome;

import gameUtil.resource.*;
import util.ConsoleColor;

/**
 * Represents a sea biome, no resource associated.
 */
public class Sea extends Biome {
    
    public static final Sea SEA = new Sea("Sea", null, ConsoleColor.BLUE_BG);

    private Sea(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}