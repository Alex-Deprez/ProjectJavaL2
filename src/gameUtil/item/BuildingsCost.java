package gameUtil.item;

import java.util.HashMap;
import gameUtil.building.*;
import util.NonExistentBuildingException;

import gameUtil.player.*;


/**
 * Represents different types of trades available in the game.
 * Each trade type has an associated cost defined by a map of resources and their required quantities.
 */
public class BuildingsCost {
    private final Player player;
    private final HashMap<Building, HashMap<Item,Integer>> tableCost;

    /**
     * Constructs a BuildingsCost empty
     */
    public BuildingsCost() {
        this.tableCost = new HashMap<>();
        this.player = new AresPlayer("generique");
    }
    /**
     * Construct a BuildingsCost with the specified resource cost.
     */
    public BuildingsCost(HashMap<Building, HashMap<Item,Integer>> tableCost){
        this.tableCost = tableCost;
        this.player = new AresPlayer("generique");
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

     * @param building the builbing to add
     * @param cost the cost to add of building
     */
    public void addCost(Building building,HashMap<Item,Integer> cost){
        if(cost != null){
            Building b = building.generiqueInstance();
            if (!tableCost.containsKey(b)){
            tableCost.put(b, cost);
        }
        else {
            tableCost.get(b).putAll(cost);
        }
        }
    }

    /**
     * Retrieves the cost of the buildings.
     * @param building the build we want to have cost
     * @return a HashMap representing the required resources and their quantities
     */
    public HashMap<Item, Integer> getCost(Building building) {
        return this.tableCost.get(building.generiqueInstance());
    }

    public String stringBuildingCost(Building building) throws NonExistentBuildingException {
        String cost = "Pour poser ce bâtiment il faut :";
        Building b = building.generiqueInstance();
        if (!tableCost.containsKey(b)){
            throw new NonExistentBuildingException("building " + b + " not found");
        }
        else {
            if (!tableCost.get(b).isEmpty()) {
                for (Item item : this.tableCost.get(b).keySet()) {
                    cost += "\n" + this.getCost(b).get(item) + " " + item.toString();
                }
                return cost;
            } else {
                return "Ce bâtiment ne nécessite pas de ressource";
            }
        }
    }

}