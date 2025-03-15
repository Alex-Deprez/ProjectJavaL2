package action;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.ConqueringPlayer;

import java.lang.reflect.Array;
import java.util.*;

import javax.swing.text.html.parser.Entity;

/**
 * Represent the Buy action to buy something on a shop
 */
public class Buy extends Action {
    private final ArrayList<util.Entity> consumablesAvailable;
    private final EntitiesCost consumablesCost;
    /**
     * Create the Build action
     * @param name the name of the action
     * @param consumables the list of building available
     */
    public Buy(String name, EntitiesCost consumablEntitiesCost) {
        super(name, null);
        this.consumablesAvailable = new ArrayList<util.Entity>();
        this.consumablesCost = consumablEntitiesCost;
    }

    /**
     * Will buy a consumable  by a player
     * @param player the player that will execute the action
     */
    public void execute(ConqueringPlayer player) {
        InteractiveListChooser<util.Entity> ChooseItem = new InteractiveListChooser<util.Entity>();
        Consumable wishedItem = (Consumable) ChooseItem.choose("le consomable que vous voulez acheter",this.consumablesAvailable);
        if(wishedItem == null){
            return;
        }
        if (wishedItem == Soldier.INSTANCE){
            player.addItem(wishedItem, 5);
            return;
        }
        Cost cost = this.consumablesCost.getCost(wishedItem);
        for (Map.Entry<Item,Integer> entry: cost.getRequirements().entrySet()) {
            player.removeItem(entry.getKey(), entry.getValue());
        }
        
        player.addItem(wishedItem,1);
    }

    public boolean canExecute(ConqueringPlayer player) {
        this.consumablesCost.getTableCost().forEach( (entity, cost) -> {
    		if(cost.isEnough(player.getInventory())){
                this.consumablesAvailable.add(entity);
            }
    	} ); 
        return this.consumablesAvailable.size() > 0;
    }
}
