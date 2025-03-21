package gameUtil.cost;

import java.lang.reflect.Array;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map;

import gameUtil.building.Army;
import gameUtil.item.Item;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import util.Entity;
import util.NonExistentEntityException;

public class EntitiesCost {

	private final Map<Entity, Cost> tableCost;

    /**
     * Constructs an empty EntitiesCost.
     */
    public EntitiesCost() {
        this(new HashMap<>());
    }
    
    /**
     * Constructs a EntitiesCost with the specified cost.
     */
    public EntitiesCost(Map<Entity, Cost> tableCost) {
        this.tableCost = tableCost;
    }

    /**
     * Return the table of cost of entities
     * @return the attribute tableCost
     */
    public Map<Entity, Cost> getTableCost(){
        return this.tableCost;
    }

    /**
     * Add/Update the cost of a building in table cost 
     * @param entity the entity to Entity
     * @param cost the cost to add of building 
     */
    public void addCost(Entity entity, Cost cost){
    	if ((entity != null) || (cost == null)) {
	        this.getTableCost().put(entity, cost);
    	}
    }
    
    

    /**
     * Retrieves the cost of the building.
     * @param entity the entity we want to have cost
     * @return a cost representing the required items and their quantities
     */
    public Cost getCost(Entity entity) {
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
    public List<Entity> available(ConqueringPlayer player) {
    	List<Entity> res = new ArrayList<>();
    	this.getTableCost().forEach( (entity, cost) -> {
    		if(cost.isEnough(player.getInventory())){
                res.add(entity);
            }
    	} );
        return res; 
    }

    public List<Entity> availableAres(AresPlayer player) {
        List<Entity> res = new ArrayList<>();
        this.getTableCost().forEach( (entity, cost) -> {
            if(cost.isEnough(player.getInventory())){
                if(entity.getName() == Army.INSTANCE.getName() && player.getNbSoldiers() > 0){
                    res.add(entity);
                }
                else if(entity.getName() != Army.INSTANCE.getName()){
                    res.add(entity);
                }

            }
        } );
        return res;
    }

    public void buyEntity(ConqueringPlayer player,Entity entity) throws NonExistentEntityException {
        int i =0;
        List<Entity> keys = new ArrayList<>(this.tableCost.keySet());
        while (!keys.get(i).getName().equals(entity.getName())){
            i++;
            if (i == this.tableCost.size()){
                throw new NonExistentEntityException("Error : entity " + entity.getName() + " not found");
            }
        }
        Cost cost = this.getTableCost().get(keys.get(i));
        for (Item key: cost.getRequirements().keySet()) {
            player.getInventory().put(key, player.getInventory().get(key) - this.getCost(keys.get(i)).getItemQuantity(key));
        }
    }
    

    // TODO make it with parameters : <entity_name> => resource:qty  resource:qty...
    public String stringCost(Entity entity) throws NonExistentEntityException {
        int i =0;
        List<Entity> keys = new ArrayList<>(this.tableCost.keySet());
        while (!keys.get(i).getName().equals(entity.getName())){
            i++;
            if (i == this.tableCost.size()){
                throw new NonExistentEntityException("Error : entity " + entity.getName() + " not found");
            }
        }
    	Cost cost = this.getTableCost().get(keys.get(i));
    	String str = entity.getName() /*(entity?)*/ + " => ";
        if (!cost.isEmpty()) {
        	for (Item item : cost.getRequirements().keySet()) {
            	str += " " + item.toString() + ":" + this.getCost(keys.get(i)).getItemQuantity(item);
            }
			return str;
		}
		return str + "(free)";
	}

}