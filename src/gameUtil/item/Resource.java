package gameUtil.item;


/**
 * Represents a resource that can be harvested in a biome or traded.
 */
public abstract class Resource extends Item {
	
	// JAVADOC
    protected Resource(String name){
        super(name);
    }
}