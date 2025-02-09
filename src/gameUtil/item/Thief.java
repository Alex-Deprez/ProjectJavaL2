package gameUtil.item;


/**
 * Represents a thief that can be used or bought.
 */
public class Thief extends Consumable {

    public static final Thief INSTANCE = new Thief("Thief");
    
    // JAVADOC
    private Thief(String name){
        super(name);
    }
}