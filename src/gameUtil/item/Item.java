package gameUtil.item;

import util.Entity;

/**
 * Represents an item that can be found, bought, harvested, traded or crafted in the game.
 */
public abstract class Item extends Entity{
	
	
	// JAVADOC
    protected Item(String name){
        super(name);
    }
    
	// JAVADOC
    public String toString(){
        return this.getName();
    }
}