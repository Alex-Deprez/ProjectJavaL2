package gameUtil.item;

/**
 * Represents a sheep that can be harvested in a biome or traded.
 */
public class Sheep extends Resource {

    public static final Sheep SHEEP = new Sheep("Sheep");

    private Sheep(String name){
        super(name);
    }
}