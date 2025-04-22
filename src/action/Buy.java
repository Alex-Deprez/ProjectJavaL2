package action;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.*;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.RandomListChooser;
import gameUtil.player.ConqueringPlayer;
import java.util.*;

/**
 * Represent the Buy action to buy something on a shop
 */
public class Buy extends Action {
    private final List<Consumable> consumablesAvailable;
    private final EntitiesCost<Consumable> consumablesCost;
    /**
     * Create the Build action
     * @param name the name of the action
     * @param consumablEntitiesCost the list of consumable available
     */
    public Buy(String name, EntitiesCost<Consumable> consumablEntitiesCost) {
        super(name, null);
        this.consumablesAvailable = new ArrayList<Consumable>();
        this.consumablesCost = consumablEntitiesCost;
    }

    /**
     * Will execute the buy action for the player by providing him a list of things he can buy
     * @param player the player that will execute the action
     */
    public void execute(ConqueringPlayer player) {
        InteractiveListChooser<Consumable> ChooseItem = new InteractiveListChooser<Consumable>();
        Consumable wishedItem = ChooseItem.choose("le consomable que vous voulez acheter",this.consumablesAvailable);
        if(wishedItem == null){
            System.out.println("Vous n'avez rien acheté");
            return;
        }
        if (wishedItem == Soldier.INSTANCE){
            System.out.println("Vous avez acheté 5 Soldats");
            player.addItem(wishedItem, 5);
            return;
        }
        Cost cost = this.consumablesCost.getCost(wishedItem);
        for (Map.Entry<Item,Integer> entry: cost.getRequirements().entrySet()) {
            player.removeItem(entry.getKey(), entry.getValue());
        }
        System.out.println("Vous avez acheté " + wishedItem);
        player.addItem(wishedItem,1);
    }

    /**
     * Will execute the buy action for the player by providing him a list of things he can buy, the chosen item is random
     * @param player the player that will execute the action
     */
    public void executeRandom(ConqueringPlayer player) {
        RandomListChooser<Consumable> ChooseItem = new RandomListChooser<Consumable>();
        Consumable wishedItem = ChooseItem.choose("le consomable que vous voulez acheter",this.consumablesAvailable);
        if(wishedItem == null){
            System.out.println("Vous n'avez rien acheté");
            return;
        }
        if (wishedItem == Soldier.INSTANCE){
            System.out.println("Vous avez acheté 5 Soldats");
            player.addItem(wishedItem, 5);
            return;
        }
        Cost cost = this.consumablesCost.getCost(wishedItem);
        for (Map.Entry<Item,Integer> entry: cost.getRequirements().entrySet()) {
            player.removeItem(entry.getKey(), entry.getValue());
        }
        System.out.println("Vous avez acheté " + wishedItem);
        
        player.addItem(wishedItem,1);
    }

    /**
     * Check if the player can at least buy one of the item based on his actual resources
     * @param player the player that will execute the action
     * @return boolean true if the conditions are fulfilled, false in the other case
     * @throws Exception
     */
    public boolean canExecute(ConqueringPlayer player) {
        this.consumablesAvailable.clear();
        this.consumablesCost.getTableCost().forEach( (entity, cost) -> {
    		if(cost.isEnough(player.getInventory())){
                this.consumablesAvailable.add(entity);
            }
    	} ); 
        return this.consumablesAvailable.size() > 0;
    }
}
