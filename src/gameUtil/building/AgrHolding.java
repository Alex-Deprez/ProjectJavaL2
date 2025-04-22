package gameUtil.building;

import gameUtil.player.*;


/**
 * Represents an Agricultural Holding building in the game.
 * An Agricultural Holding is an upgraded version of a Farm with a higher harvest rate.
 */
public class AgrHolding extends Farm {
    
    private static final int DEFAULT_HARVEST_RATE = 2;
    private static final String DEFAULT_NAME = "Agricultural Holding";
    public static final AgrHolding INSTANCE = new AgrHolding(null);

    /**
     * Constructs an Agricultural Holding building for the specified player with default values.
     * @param player the player who owns the Agricultural Holding
     */
    public AgrHolding(ConqueringPlayer player) {
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE);
    }
    
    /**
     * Constructs an Agricultural Holding with a specified player, name, and harvest rate.
     * @param player      the player who owns the Agricultural Holding
     * @param name        the name of the Agricultural Holding
     * @param harvestRate the harvest rate of the Agricultural Holding
     */
    protected AgrHolding(ConqueringPlayer player, String name, int harvestRate) {
        super(player, name, harvestRate);
    }

    /**
     * @return the instance of the entity
     */
    public AgrHolding generiqueInstance() {
        return INSTANCE;
    }
    
    /**
     * Upgrades the Agricultural Holding. In this case, the Agricultural Holding cannot be upgraded.
     * @return the current instance of the Agricultural Holding (no upgrade occurs)
     */
    public AgrHolding upgrade() {
        return this;
    }
}