package gameUtil.item;


/**
 * Represents wood that can be harvested in a biome or traded.
 */
public class Wood extends Resource {

    public static final Wood INSTANCE = new Wood("Wood");
    
    // JAVADOC
    private Wood(String name){
        super(name);
    }
}