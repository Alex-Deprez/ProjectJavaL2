package gameUtil.biome;

import gameUtil.item.*;
import util.ConsoleColor;


/**
 * Represents a pasturage biome, sheep resource associated.
 */
public class Pasturage extends Biome {

    public static final Pasturage INSTANCE = new Pasturage("Pasturage", Sheep.INSTANCE, ConsoleColor.GREEN_BG_BRIGHT);

    private Pasturage(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}