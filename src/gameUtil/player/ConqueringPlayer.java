package gameUtil.player;

import util.*;
import gameUtil.item.*;
import java.util.*;
import static java.lang.Math.abs;
import gameUtil.building.*;


/**
 * Represents a player who's capable of conquering territories and managing items.
 * This player has an inventory of items and a territory that contains conquered positions.
 */
public abstract class ConqueringPlayer extends Player {
    
    private HashMap<Building, List<Position>> territory;
    private HashMap<Item, Integer> inventory;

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
     * Returns the territory of the player, organized by building and positions.
     * @return a map of buildings to lists of positions
     */
    public HashMap<Building, List<Position>> getTerritory() {
        return this.territory;
    }

    /**
     * Returns the inventory of items the player owns, mapped to quantities.
     * @return a map of items to their quantities
     */
    public HashMap<Item, Integer> getInventory() {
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
     * Adds a conquered position to the player's territory under a specific building.
     * @param bat the building to associate with the position
     * @param position  the position to be added to the territory
     */
    public void addConqueredPosition(Building bat, Position position) {
        List<Position> builds=this.territory.get(bat);
        if(builds != null ){
            builds.add(position);
        }
        else{
            this.territory.put(bat,new ArrayList<Position>());
            this.territory.get(bat).add(position);
        }
        
    }

    /**
     * Removes a conquered position from the player's territory under a specific building.
     * @param bat the building to which the position is associated
     * @param position  the position to be removed from the territory
     */
    public void removeConqueredPosition(Building bat, Position position) {
        List<Position> builds=this.territory.get(bat);
        if(builds != null ){
            builds.remove(position);
        }

    }

    /**
     * Upgrades a conquered position from one building to another.
     * @param b1        the current building of the position
     * @param b2        the new building to upgrade to
     * @param position  the position to upgrade
     */
    public void upgradeConqueredPosition(Building b1, Building b2, Position position) {
        this.removeConqueredPosition(b1, position);
        this.addConqueredPosition(b2, position);
    }

    /**
     * Adds a specified amount of a item to the player's inventory.
     * @param item      the item to add
     * @param number    the number of the item to add
     */
    public void addItem(Item item, Integer number) {
        this.updateItem(item, abs(number));
    }

    /**
     * Removes a specified amount of a item from the player's inventory.
     * @param item      the item to remove
     * @param number    the number of the item to remove
     */
    public void removeItem(Item item, Integer number) {
        this.updateItem(item, -abs(number));
    }

    /**
     * Updates the amount of a item in the player's inventory.
     * @param item      the item to update
     * @param number    the change in the number of the item (positive or negative)
     */
    private void updateItem(Item item, Integer number) {
        HashMap<Item, Integer> inv = this.getInventory();
        int currentNb = inv.get(item);
        inv.replace(item, currentNb + (number));
    }


	// FIXME type de retour de la methode en BOOLEAN + il suffit juste checker pour un unique achat
	// la verification d'une LISTE de coût doit se faire dans la classe d'action Build/etc...
	// car c'est elle qui propose les achats possibles ou non possibles, ce qui permet aussi
	// de les separer et de les afficher differement, car impossible de retourner un tuple de Liste
	// a moins de creer un type Tuple
    /**
     * Checks if the player has enough resources to trade for a specific trade type.
     * @param buildingsCost the trade type to check resources for
     * @return list of building who player can build 
     */
    public List<Building> hasNecessaryItems(BuildingsCost buildingsCost) {
        ArrayList<Building> res = new ArrayList<Building>();
        for(Map.Entry<Building, HashMap<Item,Integer>> entry : buildingsCost.getTableCost().entrySet()){
            boolean valid=true ;
            for(Map.Entry<Item, Integer> cost : entry.getValue().entrySet()){
                int x = this.inventory.get(cost.getKey());
                if(x<cost.getValue()){
                    valid = false;
                }
            }
            if(valid){
                res.add(entry.getKey());
            }
        }
        return res; 
    }
}