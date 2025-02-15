package gameUtil.item;


/**
 * Represents a soldier that can be used or bought.
 */
public class Soldier extends Consumable {

    public static final Soldier INSTANCE = new Soldier("Soldier");

    
    private Soldier(String name){
        super(name);
    }
}