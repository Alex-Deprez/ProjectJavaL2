package gameUtil.biome;

import gameUtil.item.*;
import util.ConsoleColor;


/**
 * Represents a mountain biome, ore resource associated.
 */
public class Mountain extends Biome {

    public static final Mountain INSTANCE = new Mountain("Mountain", Ore.INSTANCE, ConsoleColor.YELLOW_BG);

    private Mountain(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}