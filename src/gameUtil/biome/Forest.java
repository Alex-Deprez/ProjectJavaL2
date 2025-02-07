package gameUtil.biome;

import gameUtil.resource.*;
import util.ConsoleColor;

/**
 * Represents a forest biome, wood resource associated.
 */
public class Forest extends Biome {

    public static final Forest FOREST = new Forest("Forest", Wood.WOOD, ConsoleColor.GREEN_BG);

    private Forest(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}