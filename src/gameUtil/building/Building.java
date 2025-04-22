package gameUtil.building;

import gameUtil.player.*;
import util.Entity;


/**
 * Represents a building in the game.
 * Each building is associated with a player, has a name, and a harvest rate.
 */
public abstract class Building extends Entity{
    
    private final ConqueringPlayer player;
    private final int harvestRate;
    
    /**
     * Constructs a building with the specified player, name, and harvest rate.
     * @param player      the player who owns the building
     * @param name        the name of the building
     * @param harvestRate the rate at which the building generates resources
     */
    protected Building(ConqueringPlayer player, String name, int harvestRate) {
    	super(name);
    	this.player = player;
        this.harvestRate = harvestRate;
    }

    /**
     * Retrieves the player who owns this building.
     * @return the player associated with this building
     */
    public ConqueringPlayer getPlayer() {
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
     * Upgrades the building to a more advanced version.
     * @return the upgraded version of the building
     */
    public abstract Building upgrade();

    /**
     * Will create a new instance of the building for the player
     * @param player the player that will create this new instance
     * @return the new instance of the building
     */
    public abstract Building newInstanceOf(ConqueringPlayer player);

    /**
     * Returns a string representation of the building.
     * @return a string describing the building, its owner, and its harvest rate
     */
    public String toString() {
        if (this.getPlayer() == null){
            return this.getName() ;
        }

        return "This " + this.getName() +
        		" is owned by " + this.getPlayer().getName() +
        		" and has a harvest rate of " + this.getHarvestRate();
    }

    /**
     * Determines whether the building is equal to another object.
     * @param obj the object to compare with
     * @return true if the object is a building with the same name and player, false otherwise
     */
    public boolean equals(Object obj) {
        if (obj instanceof Building building) {
            return this.getName().equals(building.getName());
        }
        return false;
    }
}