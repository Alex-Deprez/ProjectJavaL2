package gameUtil.item;

import java.util.HashMap;
import gameUtil.building.*;
import util.NonExistentBuildingException;

/**
 * Represents different types of trades available in the game.
 * Each trade type has an associated cost defined by a map of resources and their required quantities.
 */
public class BuildingsCost {
    
    private final HashMap<Building, HashMap<Item,Integer>> tableCost;

    /**
     * Constructs a BuildingsCost empty
     */
    public BuildingsCost() {
        this.tableCost = new HashMap<>();
    }
    /**
     * Construct a BuildingsCost with the specified resource cost.
     */
    public BuildingsCost(HashMap<Building, HashMap<Item,Integer>> tableCost){
        this.tableCost = tableCost;
    }
    /**
     * Return the table of cost of buildings
     * @return the attribute tableCost
     */
    public HashMap<Building, HashMap<Item,Integer>> getTableCost(){
        return this.tableCost;
    }

    /**
     * Update the table cost with a new building price 
     * @param bat the building to add
     * @param cost the cost to add of bat 
     */
    public void addCost(Building bat,HashMap<Item,Integer> cost){
        if(cost != null){
        if (!tableCost.containsKey(bat)){
            tableCost.put(bat, cost);
        }
        else {
            tableCost.get(bat).putAll(cost);
        }
        }
    }

    /**
     * Retrieves the cost of the buildings.
     * @param bat the build we want to have cost 
     * @return a HashMap representing the required resources and their quantities
     */
    public HashMap<Item, Integer> getCost(Building bat) {
        return this.tableCost.get(bat);
    }

    public String stringBuildingCost(Building building) throws NonExistentBuildingException {
        String cost = "Pour poser ce bâtiment il faut :";
        if (!tableCost.containsKey(building)){
            throw new NonExistentBuildingException("building " + building + " not found");
        }
        else {
            if (!tableCost.get(building).isEmpty()) {
                for (Item item : this.tableCost.get(building).keySet()) {
                    cost += "\n" + this.getCost(building).get(item) + " " + item.toString();
                }
                return cost;
            } else {
                return "Ce bâtiment ne nécessite pas de ressource";
            }
        }
    }

}