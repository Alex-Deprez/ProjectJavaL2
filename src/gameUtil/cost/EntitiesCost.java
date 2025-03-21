package gameUtil.cost;


import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


import gameUtil.building.Army;
import gameUtil.item.Item;

import gameUtil.item.Soldier;
import gameUtil.player.ConqueringPlayer;

import util.NonExistentEntityException;

public class EntitiesCost<T> {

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
    
	// FIXME type de retour de la methode en BOOLEAN + il suffit juste checker pour un unique achat
 	// la verification d'une LISTE de coût doit se faire dans la classe d'action Build/etc...
 	// car c'est elle qui propose les achats possibles ou non possibles, ce qui permet aussi
 	// de les separer et de les afficher differement, car impossible de retourner un tuple de Liste
 	// a moins de creer un type Tuple
     /**
      * Checks what are the player options in terms of entities.
      * @param player	the player to check
      * @return list of building the player can build 
      */
    public List<T> available(ConqueringPlayer player) {
    	List<T> res = new ArrayList<>();
    	this.getTableCost().forEach( (entity, cost) -> {
            if(entity.getClass().getName() == Army.INSTANCE.getClass().getName() && player.getInventory().get(Soldier.INSTANCE) > 0){
                res.add(entity);
            }
            else if(entity.getClass().getName() != Army.INSTANCE.getClass().getName()){
                res.add(entity);
            }

        } );
        return res; 
    }


    public void buyEntity(ConqueringPlayer player,T entity) throws NonExistentEntityException {
        
        if (this.tableCost.get(entity) == null){
            throw new NonExistentEntityException("Error : entity " + entity.toString() + " not found");
        }
        
        Cost cost = this.getTableCost().get(entity);
        for (Map.Entry<Item,Integer> entry: cost.getRequirements().entrySet()) {
            player.removeItem(entry.getKey(), entry.getValue());
        }
    }
    

    // TODO make it with parameters : <entity_name> => resource:qty  resource:qty...
    public String stringCost(T entity) throws NonExistentEntityException {
        int i =0;
        List<T> keys = new ArrayList<>(this.tableCost.keySet());
        while (!keys.get(i).equals(entity)){
            i++;
            if (i == this.tableCost.size()){
                throw new NonExistentEntityException("Error : entity " + entity.toString() + " not found");
            }
        }
    	Cost cost = this.getTableCost().get(keys.get(i));
    	String str = entity.toString() /*(entity?)*/ + " => ";
        if (!cost.isEmpty()) {
        	for (Item item : cost.getRequirements().keySet()) {
            	str += " " + item.toString() + ":" + this.getCost(keys.get(i)).getItemQuantity(item);
            }
			return str;
		}
		return str + "(free)";
	}

}