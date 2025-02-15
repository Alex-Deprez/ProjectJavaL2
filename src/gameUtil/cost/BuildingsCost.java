package gameUtil.cost;

import java.util.HashMap;
import gameUtil.item.*;
import util.Entity;
import util.NonExistentEntityException;

/**
 * Represents different types of trades available in the game.
 * Each trade type has an associated cost defined by a map of resources and their required quantities.
 */
public class BuildingsCost extends EntitiesCost{

    /**
     * Constructs an empty BuildingsCost.
     */
    public BuildingsCost() {
        super();
    }
    
    /**
     * Constructs a BuildingsCost with the specified (Building,Cost).
     */
    public BuildingsCost(HashMap<Entity, Cost> tableCost) {
        super(tableCost);
    }

    // TODO make it with parameters : <building_name> => resource:qty  resource:qty...
    public String stringCost(Entity entity) throws NonExistentEntityException {
    	if (!this.getTableCost().containsKey(entity)){
        	throw new NonExistentEntityException("Error : entity " + entity + " not found");
        }
    	Cost cost = this.getTableCost().get(entity);
    	String str = entity /*(entity?)*/ + " =>";
        if (!cost.isEmpty()) {
        	for (Item item : cost.getRequirements().keySet()) {
            	str += item.toString() + ":" + this.getCost(entity).getItemQuantity(item);
            }
			return str + '\n';
		}
		return str + " (free)";
	}

}