package gameUtil.cost;


import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


import gameUtil.item.Item;

import gameUtil.player.ConqueringPlayer;

import util.Entity;
import util.NonExistentEntityException;
import util.NotEnougthItem;

public class EntitiesCost<T extends Entity> {

	private final Map<T, Cost> tableCost;

    /**
     * Constructs an empty EntitiesCost.
     */
    public EntitiesCost() {
        this(new HashMap<>());
    }
    
    /**
     * Constructs a EntitiesCost with the specified cost.
     */
    public EntitiesCost(Map<T, Cost> tableCost) {
        this.tableCost = tableCost;
    }

    /**
     * Return the table of cost of entities
     * @return the attribute tableCost
     */
    public Map<T, Cost> getTableCost(){
        return this.tableCost;
    }

    /**
     * Add/Update the cost of a building in table cost 
     * @param entity the entity to Entity
     * @param cost the cost to add of building 
     */
    public void addCost(T entity, Cost cost){
    	if ((entity != null) || (cost == null)) {
	        this.getTableCost().put(entity, cost);
    	}
    }
    
    

    /**
     * Retrieves the cost of the building.
     * @param entity the entity we want to have cost
     * @return a cost representing the required items and their quantities
     */
    public Cost getCost(T entity) {
        return this.tableCost.get(entity);
    }
    

     /**
      * Checks if the player can buy the entity.
      * @param player the player to check
      * @return True if the player can buy the entity, false otherwise
      */
    public boolean available(ConqueringPlayer player) {
        List<T> res = new ArrayList<>();
        this.getTableCost().forEach( (entity, cost) -> {
            if(cost.isEnough(player.getInventory())) {
                res.add(entity);
            }

        } );
        return !res.isEmpty();
    }

    /**
     * Make the player buy an entity
     * @param player the player that will buy an entity
     * @param entity the entity the player will buy
     * @throws NonExistentEntityException the entity doesn't exist
     * @throws NotEnougthItem the player doesn't have enough item to buy the entity
     */
    public void buyEntity(ConqueringPlayer player,T entity) throws NonExistentEntityException, NotEnougthItem {
        
        if (this.tableCost.get(entity) == null){
            throw new NonExistentEntityException("Error : entity " + entity.toString() + " not found");
        }
        if(!this.available(player)){
            throw new NotEnougthItem("Error: you have enough resources to buy this entity");
        }
        Cost cost = this.getTableCost().get(entity);
        for (Map.Entry<Item,Integer> entry: cost.getRequirements().entrySet()) {
            player.removeItem(entry.getKey(), entry.getValue());
        }
    }
    

    /**
     * Returns a string representation of the cost for the specified entity.
     * Format: <entity_name> => resource:qty resource:qty...
     * @param entity the entity whose cost is to be represented as a string
     * @return a formatted string of the entity's cost
     * @throws NonExistentEntityException if the entity does not exist in the cost table
     */
    public String stringCost(T entity) throws NonExistentEntityException {
        if (!this.tableCost.containsKey(entity)) {
            throw new NonExistentEntityException("Error: entity " + entity.toString() + " not found");
        }
        Cost cost = this.getTableCost().get(entity);
        String str = entity.getName() + " =>";
        if (!cost.isEmpty()) {
            for (Map.Entry<Item, Integer> entry : cost.getRequirements().entrySet()) {
                str += " " + entry.getKey().toString() + ":" + entry.getValue();
            }
        } else {
            str += " (free)";
        }
        return str;
    }

}