package gameUtil.item;


/**
 * Represents ore that can be harvested in a biome or traded.
 */
public class Ore extends Resource {

    public static final Ore INSTANCE = new Ore("Ore");
	
    // JAVADOC
    private Ore(String name){
        super(name);
    }
}