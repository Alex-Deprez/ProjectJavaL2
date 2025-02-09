package gameUtil.item;


/**
 * Represents a secret weapon that can be used or bought.
 */
public class SecretWeapon extends Consumable {

    public static final SecretWeapon INSTANCE = new SecretWeapon("Secret Weapon");
    
    // JAVADOC
    private SecretWeapon(String name){
        super(name);
    }
}