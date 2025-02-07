package gameUtil.biome;

import gameUtil.resource.*;
import util.ConsoleColor;

/**
 * Represents a pasturage biome, sheep resource associated.
 */
public class Pasturage extends Biome {

    public static final Pasturage PASTURAGE = new Pasturage("Pasturage", Sheep.SHEEP, ConsoleColor.GREEN_BG_BRIGHT);

    private Pasturage(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}