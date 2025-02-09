package gameUtil.item;


/**
 * Represents an item that can be found, bougth, harvested, traded or crafted in the game.
 */
public abstract class Item {
	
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