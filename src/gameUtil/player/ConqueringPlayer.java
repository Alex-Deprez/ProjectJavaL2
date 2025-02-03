package gameUtil.player;

import util.*;
import gameUtil.resource.*;
import java.util.*;
import static java.lang.Math.abs;

/**
 * Represents a player who is capable of conquering territories and managing resources.
 * This player has an inventory of resources and a territory that contains conquered positions.
 */
public abstract class ConqueringPlayer extends Player {
    
    private HashMap<TradeType, List<Position>> territory;
    private HashMap<Resource, Integer> inventory;

    /**
     * Constructs a ConqueringPlayer with the specified name.
     * @param name the name of the player
     */
    public ConqueringPlayer(String name) {
        super(name);
        this.territory = new HashMap<>();
        this.inventory = new HashMap<>();
    }

    /**
     * Returns the territory of the player, organized by trade type and positions.
     * @return a map of trade types to lists of positions
     */
    public HashMap<TradeType, List<Position>> getTerritory() {
        return this.territory;
    }

    /**
     * Returns the inventory of resources the player owns, mapped to quantities.
     * @return a map of resources to their quantities
     */
    public HashMap<Resource, Integer> getInventory() {
        return this.inventory;
    }

    /**
     * Returns the first letter of the player's name, capitalized.
     * @return the capitalized first letter of the player's name
     */
    public String firstLetterName() {
        return ("" + this.getName().charAt(0)).toUpperCase();
    }

    /**
     * Adds a conquered position to the player's territory under a specific trade type.
     * @param tradeType the trade type to associate with the position
     * @param position  the position to be added to the territory
     */
    public void addConqueredPosition(TradeType tradeType, Position position) {
        this.territory.get(tradeType).add(position);
    }

    /**
     * Removes a conquered position from the player's territory under a specific trade type.
     * @param tradeType the trade type to which the position is associated
     * @param position  the position to be removed from the territory
     */
    public void removeConqueredPosition(TradeType tradeType, Position position) {
        this.territory.get(tradeType).remove(position);
    }

    /**
     * Upgrades a conquered position from one trade type to another.
     * @param b1        the current trade type of the position
     * @param b2        the new trade type to upgrade to
     * @param position  the position to upgrade
     */
    public void upgradeConqueredPosition(TradeType b1, TradeType b2, Position position) {
        this.removeConqueredPosition(b1, position);
        this.addConqueredPosition(b2, position);
    }

    /**
     * Adds a specified amount of a resource to the player's inventory.
     * @param resource the resource to add
     * @param number   the number of the resource to add
     */
    public void addResource(Resource resource, Integer number) {
        this.updateResource(resource, abs(number));
    }

    /**
     * Removes a specified amount of a resource from the player's inventory.
     * @param resource the resource to remove
     * @param number   the number of the resource to remove
     */
    public void removeResource(Resource resource, Integer number) {
        this.updateResource(resource, -abs(number));
    }

    /**
     * Updates the amount of a resource in the player's inventory.
     * @param resource the resource to update
     * @param number   the change in the number of the resource (positive or negative)
     */
    private void updateResource(Resource resource, Integer number) {
        HashMap<Resource, Integer> inv = this.getInventory();
        int currentNb = inv.get(resource);
        inv.replace(resource, currentNb + (number));
    }

    /**
     * Checks if the player has enough resources to trade for a specific trade type.
     * @param tradeType the trade type to check resources for
     * @return <code>true</code> if the player has enough resources, <code>false</code> otherwise
     */
    public boolean hasNecessaryResources(TradeType tradeType) {
        // TODO: Implement logic to verify if the player has enough resources to trade for what they want
        return false; // Placeholder return
    }
}