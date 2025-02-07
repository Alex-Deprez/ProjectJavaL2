package gameUtil.item;

/**
 * Represents a thief that can be used or bought.
 */
public class Thief extends Consumable {

    public static final Thief THIEF = new Thief("Thief");

    private Thief(String name){
        super(name);
    }
}