package gameUtil.building;

import gameUtil.player.*;


/**
 * Represents a moving building in the game.
 * Each moving building is associated with a player, has a name, a harvest rate and a speed depending on directions.
 */
public abstract class MovingBuilding extends Building {
    
    private final int classicSpeed;
    private final int diagonalSpeed;
    
    /**
     * Constructs a moving building with the specified player, name, and harvest rate.
     * @param player      the player who owns the moving building
     * @param name        the name of the moving building
     * @param harvestRate the rate at which the moving building generates resources
     * @param classicSpeed the speed at which the moving building moves horizontally/vertically
     * @param diagonalSpeed the speed at which the moving building moves diagonally
     */
    protected MovingBuilding(ConqueringPlayer player, String name, int harvestRate, int classicSpeed, int diagonalSpeed) {
        super(player, name, harvestRate);
        this.classicSpeed = classicSpeed;
        this.diagonalSpeed = diagonalSpeed;
    }

    /**
     * Retrieves the player who owns this moving building.
     * @return the player associated with this moving building
     */
    public int getClassicSpeed() {
        return this.classicSpeed;
    }

    /**
     * Retrieves the harvest rate of the moving building.
     * @return the harvest rate
     */
    public int getDiagonalSpeed() {
        return this.diagonalSpeed;    
    }

    /**
     * Upgrades the moving building to a more advanced version.
     * @return the upgraded version of the moving building
     */
    public abstract Building upgrade();

    /**
     * Returns a string representation of the moving building.
     * @return a string describing the moving building, its owner, its harvest rate and its speed
     */
    public String toString() {
        return "This " + this.getName() +
        		" is owned by " + this.getPlayer().getName() + 
        		", has a harvest rate of " + this.getHarvestRate() +
        		", can move " +  this.getClassicSpeed() + " case(s) horizontally/vertically and " +
        		this.getDiagonalSpeed() + " case(s) diagonally";
    }
}