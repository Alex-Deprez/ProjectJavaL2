package gameUtil.item;

/**
 * Represents an item that can be found, bougth, harvested, traded or crafted in the game.
 */
public abstract class Item {
	
	private String name;

    protected Item(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public String toString(){
        return this.getName();
    }
}