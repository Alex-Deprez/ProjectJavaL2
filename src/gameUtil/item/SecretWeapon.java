package gameUtil.item;


/**
 * Represents a secret weapon that can be used or bought.
 */
public class SecretWeapon extends Consumable {

    public static final SecretWeapon INSTANCE = new SecretWeapon("Secret Weapon");

    
    private SecretWeapon(String name){
        super(name);
    }
}