package gameUtil.building;

import gameUtil.player.*;


/**
 * Represents an Army Camp building in the game.
 * An Army Camp is an upgraded version of an Army with a higher harvest rate.
 */
public class ArmyCamp extends Army {
    
    private static final int DEFAULT_HARVEST_RATE = 2;
    private static final int DEFAULT_NB_SOLDIERS = 0;
    private static final String DEFAULT_NAME = "Army Camp";
    public static final ArmyCamp INSTANCE = new ArmyCamp(null);

    /**
     * Constructs an Army Camp for the specified player with default values.
     * @param player the player who owns the Army Camp
     */
    public ArmyCamp(ConqueringPlayer player) {
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE, DEFAULT_NB_SOLDIERS);
    }
    
    /**
     * Constructs an Army Camp with a specified player and number of soldiers, with default values for the name and harvest rate.
     * @param player      the player who owns the Army Camp
     * @param nbSoldiers  the number of soldiers in the Army Camp
     */
    protected ArmyCamp(ConqueringPlayer player, int nbSoldiers) {
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE, nbSoldiers);
    }
    
    /**
     * Constructs an Army Camp with a specified player, name, harvest rate, and number of soldiers.
     * @param player      the player who owns the Army Camp
     * @param name        the name of the Army Camp
     * @param harvestRate the harvest rate of the Army Camp
     * @param nbSoldiers  the number of soldiers in the Army Camp
     */
    protected ArmyCamp(ConqueringPlayer player, String name, int harvestRate, int nbSoldiers) {
        super(player, name, harvestRate, nbSoldiers);
    }

    /**
     * @return the instance of the entity
     */
    public ArmyCamp generiqueInstance() {
        return INSTANCE;
    }

    /**
     * Upgrades the Army Camp. In this case, the Army Camp cannot be upgraded.
     * @return the current instance of the Army Camp (no upgrade occurs)
     */
    public ArmyCamp upgrade() {
        return this;
    }
}