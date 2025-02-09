package gameUtil.biome;

import gameUtil.item.*;
import util.ConsoleColor;


/**
 * Represents an agricultural field biome, wheat resource associated.
 */
public class AgrField extends Biome {

    public static final AgrField INSTANCE = new AgrField("Agricultural Field", Wheat.INSTANCE, ConsoleColor.YELLOW_BG_BRIGHT);

    private AgrField(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}