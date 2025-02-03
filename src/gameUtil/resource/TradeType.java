package gameUtil.resource;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents different types of trades available in the game.
 * Each trade type has an associated cost defined by a map of resources and their required quantities.
 */
public enum TradeType {
    
    HARBOR(new HashMap<>(Map.of(Resource.WOOD, 1, Resource.SHEEP, 2))),
    FARM(new HashMap<>(Map.of(Resource.WOOD, 1, Resource.ORE, 1))),
    AGR_HOLDING(new HashMap<>(Map.of(Resource.WOOD, 2, Resource.SHEEP, 1, Resource.WHEAT, 1))),
    ARMY(new HashMap<>(Map.of(Resource.WOOD, 1, Resource.SHEEP, 1, Resource.WHEAT, 1))),
    ARMY_CAMP(new HashMap<>(Map.of(Resource.WOOD, 2, Resource.ORE, 3))),
    SECRET_WEAPON(new HashMap<>(Map.of(Resource.WOOD, 1, Resource.ORE, 1))),
    THIEF(new HashMap<>(Map.of(Resource.WOOD, 1, Resource.ORE, 1, Resource.WHEAT, 1))),
    SOLDIERS_5(new HashMap<>(Map.of(Resource.ORE, 1, Resource.SHEEP, 2, Resource.WHEAT, 2)));

    private HashMap<Resource, Integer> cost;

    /**
     * Constructs a TradeType with the specified resource cost.
     * @param cost a HashMap containing the resource requirements for this trade type
     */
    private TradeType(HashMap<Resource, Integer> cost) {
        this.cost = cost;
    }

    /**
     * Retrieves the cost of the trade type.
     * @return a HashMap representing the required resources and their quantities
     */
    public HashMap<Resource, Integer> getCost() {
        return this.cost;
    }
}