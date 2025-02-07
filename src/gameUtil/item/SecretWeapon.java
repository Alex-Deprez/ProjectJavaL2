package gameUtil.item;

/**
 * Represents a scecret weapon that can be used or bought.
 */
public class SecretWeapon extends Consumable {

    public static final SecretWeapon SECRET_WEAPON = new SecretWeapon("Secret Weapon");

    private SecretWeapon(String name){
        super(name);
    }
}