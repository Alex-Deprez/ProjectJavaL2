package gameUtil.building;

import gameUtil.player.*;


/**
 * Represents a Farm building in the game.
 * A Farm generates resources with a default harvest rate and can be upgraded to an Agricultural Holding.
 */
public class Farm extends Building {
    
    private static final int DEFAULT_HARVEST_RATE = 1;
    private static final String DEFAULT_NAME = "Farm";
    public static final Farm INSTANCE = new Farm(null);

    /**
     * Constructs a Farm building for the specified player with default settings.
     * @param player the player who owns the Farm
     */
    public Farm(ConqueringPlayer player) {
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE);
    }
    
    /**
     * Constructs a Farm with a specified player, name, and harvest rate.
     * @param player      the player who owns the Farm
     * @param name        the name of the Farm
     * @param harvestRate the harvest rate of the Farm
     */
    protected Farm(ConqueringPlayer player, String name, int harvestRate) {
        super(player, name, harvestRate);
    }

    /**
     * Create a new instance of a Farm for the player
     * @param player the player that will create this new instance
     * @return the new instance of Farm of the player
     */
    public Farm newInstanceOf(ConqueringPlayer player) {
        return new Farm(player);
    }

    /**
     * @return the instance of the entity
     */
    public Farm generiqueInstance() {
        return INSTANCE;
    }
    
    /**
     * Upgrades the Farm to an Agricultural Holding.
     * @return the upgraded Agricultural Holding
     */
    public AgrHolding upgrade() {
        return new AgrHolding(this.getPlayer());
    }
}