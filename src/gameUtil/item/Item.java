package gameUtil.item;

import util.Entity;

/**
 * Represents an item that can be found, bought, harvested, traded or crafted in the game.
 */
public abstract class Item extends Entity{


    /**
     * Create an item with a name
     * @param name the name of the item
     */
    protected Item(String name){
        super(name);
    }

    /**
     * Get the name of the item
     * @return the name of the item
     */
    public String toString(){
        return this.getName();
    }
}