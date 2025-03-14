package action;

import java.util.HashMap;


import gameUtil.item.*;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.*;
import util.Board;

import java.util.ArrayList;

public class Exchange extends Action {
    private ArrayList<Resource> resources ;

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
        
        HashMap<Item, Integer> resources = player.getInventory();
        InteractiveListChooser<Item> ChooseItem = new InteractiveListChooser<Item>();
        Item wishedItem = ChooseItem.choose("la ressource que vous voulez",this.resources);
        Item itemToExhange = ChooseItem.choose("la ressource à échanger",new ArrayList<Item>(resources.keySet()));



    }

    @Override
    public boolean canExecute(ConqueringPlayer player) throws Exception {
        return true;
    }


}
