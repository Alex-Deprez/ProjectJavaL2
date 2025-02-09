package gameUtil.item;

import java.util.HashMap;
import gameUtil.building.*;

// FIXME class name, content in general
/**
 * Represents different types of trades available in the game.
 * Each trade type has an associated cost defined by a map of resources and their required quantities.
 */
public class TradeType {
    
    private HashMap<Building, HashMap<Item,Integer>> tableCost;

    /**
     * Constructs a TradeType with the specified resource cost.
     */
    public TradeType() {
        this.tableCost = new HashMap<>();
    }

    /**
     * Return the table of cost of buildings
     * @return the attibute tableCost
     */
    public HashMap<Building, HashMap<Item,Integer>> getTableCost(){
        return this.tableCost;
    }

    /**
     * Update the table cost with a new building price 
     * @param bat the builbing to add
     * @param cost the cost to add of bat 
     */
    public void addCost(Building bat,HashMap<Item,Integer> cost){
        this.tableCost.put(bat,cost);
    }

    /**
     * Retrieves the cost of the buildings.
     * @param bat the build we want to have cost 
     * @return a HashMap representing the required resources and their quantities
     */
    public HashMap<Item, Integer> getCost(Building bat) {
    	// FIXME
        return this.tableCost.get(bat);
    }

}