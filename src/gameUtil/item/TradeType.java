package gameUtil.item;

import java.util.HashMap;
import gameUtil.building.*;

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
     * Retrun the table of cost od buildings
     * @return the attivute tableCost
     */
    public HashMap<Building, HashMap<Item,Integer>> getTableCost(){
        return this.tableCost;
    }

    /**
     * Update teh table cost with a new batiment price 
     * @param bat the batiment to add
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
        return this.tableCost.get(bat);
    }

}