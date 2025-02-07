package gameUtil.biome;

import gameUtil.resource.*;
import util.ConsoleColor;

/**
 * Represents an agricultural field biome, wheat resource associated.
 */
public class AgrField extends Biome {

    public static final AgrField AGR_FIELD = new AgrField("Agricultural Field", Wheat.WHEAT, ConsoleColor.YELLOW_BG_BRIGHT);

    private AgrField(String name, Resource resource, String bgColor){
        super(name,resource,bgColor);
    }
}