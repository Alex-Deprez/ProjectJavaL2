package gameUtil.item;


/**
 * Represents a consumable that can be used or bought.
 */
public abstract class Consumable extends Item {

    /**
     * Create a Consumable with a name
     * @param name the name of the Consumable
     */
    protected Consumable(String name){
        super(name);
    }
}