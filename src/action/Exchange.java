package action;

import java.util.HashMap;


import gameUtil.item.*;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.*;
import util.Board;
import java.util.ArrayList;

public class Exchange extends Action {
    private ArrayList<Resource> resources ;
    private ArrayList<Resource> exchangeableResources;

    /**
     * Create the Exchange action
     * @param name the name of the action
     * @param board the board on which we
     */
    public Exchange(String name, Board board,ArrayList<Resource> resources) {
        super(name, board);
        this.resources = resources;
    }

   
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
        player.removeItem(itemToExhange,-3);
    }

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        if (this.exchangeableResources == null) {
            this.exchangeableResources = new ArrayList<>();
        }
        HashMap<Item, Integer> inventory = player.getInventory();
        this.exchangeableResources.clear();
        for (Resource resource : this.resources) {
            if(inventory.containsKey(resource)){
                if(  inventory.get(resource) >=3){
                    this.exchangeableResources.add(resource);
                }
                    
            }
        }
        return this.exchangeableResources.size() > 0;
    }


}
