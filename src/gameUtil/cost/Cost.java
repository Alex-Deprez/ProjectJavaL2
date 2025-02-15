package gameUtil.cost;

import java.util.*;
import gameUtil.item.*;
import static java.lang.Math.abs;

// JAVADOC
/**
 * 
 */
public class Cost{

	private HashMap<Item,Integer> requirements;
	

	public Cost(){
		this(new HashMap<>());
	}

	/**
	 * 
	 */
	public Cost(HashMap<Item,Integer> requirements){
		this.requirements = (requirements != null)? requirements : new HashMap<>();;
	}

	/**
	 * 
	 */
	public HashMap<Item,Integer> getRequirements(){
		return this.requirements;
	}
	
	/**
	 * 
	 */
	public boolean isEmpty(){
		return this.getRequirements().isEmpty();
	}
	
	/**
	 * 
	 */
	public int getItemQuantity(Item item){
		HashMap<Item,Integer> req = this.getRequirements();
		if (req.containsKey(item)){
			return req.get(item);
		}
		return 0;
	}
	
	/**
	 * 
	 */
	public void addToCost(Item item, Integer quantity){
		this.updateItemQuantity(item, abs(quantity));
	}
	
	/**
	 * 
	 */
	public void removeToCost(Item item, Integer quantity){
		this.updateItemQuantity(item, -abs(quantity));
	}
	
	/**
	 * 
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
	 * 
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