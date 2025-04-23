package gameUtil.cost;

import java.util.HashMap;
import java.util.Map;
import gameUtil.item.*;

/**
 * Represents different types of trades available in the game.
 * Each trade type has an associated cost defined by a map of resources and their required quantities.
 */
public enum ADRequirements {
	
	/**
	 * resources needed to build a Harbor
	 */
	HARBOR(new HashMap<>(Map.of(Wood.INSTANCE, 1, Sheep.INSTANCE, 2))),
	
	/**
	 *  resources needed to build a Farm
	 */
	FARM(new HashMap<>(Map.of(Wood.INSTANCE, 1, Ore.INSTANCE, 1))),
	
	/**
	 *  resources needed to build an Agricultural Holding
	 */
	AGR_HOLDING(new HashMap<>(Map.of(Wood.INSTANCE, 2, Sheep.INSTANCE, 1, Wheat.INSTANCE, 1))),
	
	/**
	 *  resources needed to build an Army
	 */
	ARMY(new HashMap<>(Map.of(Wood.INSTANCE, 1, Sheep.INSTANCE, 1, Wheat.INSTANCE, 1,Soldier.INSTANCE,1))),
	
	/**
	 *  resources needed to build an Army Camp
	 */
	ARMY_CAMP(new HashMap<>(Map.of(Wood.INSTANCE, 2, Ore.INSTANCE, 3))),
	
	/**
	 *  resources needed to buy a Secret Weapon
	 */
	SECRET_WEAPON(new HashMap<>(Map.of(Wood.INSTANCE, 1, Ore.INSTANCE, 1))),
	
	/**
	 * resources needed to buy a Thief
	 */
	THIEF(new HashMap<>(Map.of(Wood.INSTANCE, 1, Ore.INSTANCE, 1, Wheat.INSTANCE, 1))),
	
	/**
	 *  resources needed to create 5 Soldiers
	 */
	SOLDIERS_5(new HashMap<>(Map.of(Ore.INSTANCE, 1, Sheep.INSTANCE, 2, Wheat.INSTANCE, 2)));

	
	private final Map<Item, Integer> requirements;

	/**
	 * Constructs a TradeTypeCOST with the specified resource cost.
	 * @param requirements</Item,Integer> a HashMap containing the resource requirements for this trade type
	 */
	ADRequirements(Map<Item, Integer> requirements) {
		this.requirements = requirements;
	}

	/**
	 * Retrieves the cost of the entity.
	 * @return a Cost object representing the required resources and their quantities for the entity
	 */
	public Map<Item, Integer> get() {
		return this.requirements;
	}
}