package gameUtil.item;

/**
 * Represents wood that can be harvested in a biome or traded.
 */
public class Wood extends Resource {

    public static final Wood WOOD = new Wood("Wood");

    private Wood(String name){
        super(name);
    }
}