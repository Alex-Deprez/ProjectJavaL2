package gameUtil.biome;

import gameUtil.item.*;
import util.ConsoleColor;


/**
 * Represents a forest biome, wood resource associated.
 */
public class Forest extends Biome {

    public static final Forest INSTANCE = new Forest("Forest", Wood.INSTANCE, ConsoleColor.GREEN_BG);

    private Forest(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}