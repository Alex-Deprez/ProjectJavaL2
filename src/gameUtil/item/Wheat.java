package gameUtil.item;


/**
 * Represents wheat that can be harvested in a biome or traded.
 */
public class Wheat extends Resource {

    public static final Wheat INSTANCE = new Wheat("Wheat");
    
    // JAVADOC
    private Wheat(String name){
        super(name);
    }
}