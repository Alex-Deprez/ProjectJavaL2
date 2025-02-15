package gameUtil.item;

import util.Entity;

/**
 * Represents an item that can be found, bought, harvested, traded or crafted in the game.
 */
public abstract class Item extends Entity{
	
	private final String name;
	
	// JAVADOC
    protected Item(String name){
        this.name = name;
    }

	// JAVADOC
    public String getName(){
        return this.name;
    }
    
	// JAVADOC
    public String toString(){
        return this.getName();
    }
}