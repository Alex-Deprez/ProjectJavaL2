package gameUtil.building;

import gameUtil.player.*;
import util.Entity;


/**
 * Represents a building in the game.
 * Each building is associated with a player, has a name, and a harvest rate.
 */
public abstract class Building extends Entity{
    
    private Player player;
    private int harvestRate;
    private final String name;
    
    /**
     * Constructs a building with the specified player, name, and harvest rate.
     * @param player      the player who owns the building
     * @param name        the name of the building
     * @param harvestRate the rate at which the building generates resources
     */
    protected Building(Player player, String name, int harvestRate) {
        this.player = player;
        this.name = name;
        this.harvestRate = harvestRate;
    }

    /**
     * Retrieves the player who owns this building.
     * @return the player associated with this building
     */
    public Player getPlayer() {
        return this.player;
    }
    
    public abstract Building generiqueInstance();
    
    /**
     * Retrieves the harvest rate of the building.
     * @return the harvest rate
     */
    public int getHarvestRate() {
        return this.harvestRate;
    }
    
    /**
     * Retrieves the name of the building.
     * @return the name of the building
     */
    public String getName() {
        return this.name;
    }

    /**
     * Upgrades the building to a more advanced version.
     * @return the upgraded version of the building
     */
    public abstract Building upgrade();

    // JAVADOC
    public abstract Building newInstanceOf(Player player);

    /**
     * Returns a string representation of the building.
     * @return a string describing the building, its owner, and its harvest rate
     */
    public String toString() {
        return "This " + this.getName() +
        		" is owned by " + this.getPlayer().getName() +
        		" and has a harvest rate of " + this.getHarvestRate();
    }
}