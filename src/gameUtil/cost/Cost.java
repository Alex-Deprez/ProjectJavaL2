package gameUtil.cost;

import java.util.*;
import gameUtil.item.*;
import static java.lang.Math.abs;


/**
 * A class with the Hashmap containing the cost based on the amount of some Items
 */
public class Cost{

	private HashMap<Item,Integer> requirements;

	/**
	 * Constructs an empty Cost.
	 */
	public Cost(){
		this(new HashMap<>());
	}

	/**
	 * Create a Cost based on if the Hashmap used in the parameter already have cost or not, if it does
	 * the new Cost will have the one of the parameter per default, if not, create a new HashMap.
	 */
	public Cost(HashMap<Item,Integer> requirements){
		this.requirements = (requirements != null)? requirements : new HashMap<>();;
	}

	/**
	 * @return the HashMap of Cost
	 */
	public HashMap<Item,Integer> getRequirements(){
		return this.requirements;
	}
	
	/**
	 * Verify if the HashMap got at least a cost (key Item with an Integer) in it
	 * @return true if the HashMap of cost is empty, false if else.
	 */
	public boolean isEmpty(){
		return this.getRequirements().isEmpty();
	}
	
	/**
	 * @param item the item we want to get
	 * @return the quantity of a given item
	 */
	public int getItemQuantity(Item item){
		HashMap<Item,Integer> req = this.getRequirements();
		if (req.containsKey(item)){
			return req.get(item);
		}
		return 0;
	}
	
	/**
	 * Increase the amount needed of an item
	 * @param item the item we want to increase the amount
	 * @param quantity the quantity we want to add
	 */
	public void addToCost(Item item, Integer quantity){
		this.updateItemQuantity(item, abs(quantity));
	}
	
	/**
	 * Decrease the amount needed of an item
	 * @param item the item we want to decrease the amount
	 * @param quantity the quantity we want to remove
	 */
	public void removeToCost(Item item, Integer quantity){
		this.updateItemQuantity(item, -abs(quantity));
	}
	
	/**
	 * Update the quantity needed of an item
	 * @param item the item we want to update the quantity needed
	 * @param quantity the said quantity
	 */
	private void updateItemQuantity(Item item, Integer quantity){
		int qty = this.getRequirements().get(item);
		if (qty != 0) {
			qty += quantity;
	        if(qty<0){
	        	this.getRequirements().remove(item);
	        } else {
	        	this.getRequirements().put(item, qty);
	        }
		}
	}
	
	/**
	 * Check if an item can be bought based on the inventory given
	 * @param inventory the inventory with the items and the quantity
	 * @return true if the inventory have enough of the needed quantity for the items
	 */
	public boolean isEnough(HashMap<Item, Integer> inventory) {
		boolean valid = true;
        Iterator<Map.Entry<Item, Integer>> iterator = requirements.entrySet().iterator();
        while (iterator.hasNext() && valid) {
            Map.Entry<Item, Integer> entry = iterator.next();
            Item item = entry.getKey();
            int requiredAmount = entry.getValue();
            int availableAmount = inventory.getOrDefault(item, 0);
            
            if (availableAmount < requiredAmount) {
                valid = false;
            }
        }
        return valid;
    }
}