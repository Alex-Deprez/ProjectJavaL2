package action;


import java.util.List;
import java.util.Map;

import gameUtil.item.*;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.RandomListChooser;
import gameUtil.player.*;
import map.GameMap;

import java.util.ArrayList;

public class Exchange extends Action {
    private List<Resource> resources;
    private List<Resource> exchangeableResources;

    /**
     * Create the Exchange action
     * @param name the name of the action
     * @param map the map of the game
     * @param resources the list of all resources of the game
     */
    public Exchange(String name, GameMap map,List<Resource> resources) {
        super(name, map);
        this.resources = resources;
    }

    /**
     * Execute the exchange action, asking the player which item he wants, and the one he's trading with
     * @param player the player that will execute the action
     * @throws Exception
     */
    public void execute(ConqueringPlayer player ) throws Exception {

        InteractiveListChooser<Item> ChooseItem = new InteractiveListChooser<Item>();
        Item wishedItem;
        Item itemToExhange;
        do{
        wishedItem = ChooseItem.choose("la ressource que vous voulez",this.resources);
        if(wishedItem == null){
            return;
        }
        itemToExhange = ChooseItem.choose("la ressource à échanger",this.exchangeableResources);
        }while(itemToExhange ==null);

        player.addItem(wishedItem,1);
        player.removeItem(itemToExhange,-player.getRessourceNeededForExchange());
        System.out.println(player.getName() + " à échangé " + player.getRessourceNeededForExchange() + " " + itemToExhange + " avec " + 1 + " " + wishedItem);
    }

    public void executeRandom(ConqueringPlayer player) throws Exception {
        RandomListChooser<Item> ChooseItem = new RandomListChooser<Item>();
        Item wishedItem;
        Item itemToExhange;
        do{
        wishedItem = ChooseItem.choose("la ressource que vous voulez",this.resources);
        if(wishedItem == null){
            return;
        }
        itemToExhange = ChooseItem.choose("la ressource à échanger",this.exchangeableResources);
        }while(itemToExhange ==null);

        player.addItem(wishedItem,1);
        player.removeItem(itemToExhange,-player.getRessourceNeededForExchange());
        System.out.println(player.getName() + " à échangé " + player.getRessourceNeededForExchange() + " " + itemToExhange + " avec " + 1 + " " + wishedItem);

    }

    /**
     * Check if the player have the resources to exchange at least one resource
     * @param player the player that will execute the action
     * @return boolean true if the conditions are fulfilled, false in the other case
     * @throws Exception
     */

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        player.changeRessourceNeeded();
        if (this.exchangeableResources == null) {
            this.exchangeableResources = new ArrayList<>();
        }
        Map<Item, Integer> inventory = player.getInventory();
        this.exchangeableResources.clear();
        for (Resource resource : this.resources) {
            if(inventory.containsKey(resource)){
                if(  inventory.get(resource) >=player.getRessourceNeededForExchange()){
                    this.exchangeableResources.add(resource);
                }
                    
            }
        }
        return this.exchangeableResources.size() > 0;
    }


}
