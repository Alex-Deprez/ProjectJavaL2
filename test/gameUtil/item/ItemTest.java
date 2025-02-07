package gameUtil.item;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import gameUtil.item.*;

public class ItemTest{

    @Test
    public void testGetItemsAttributes() {
        // Check WOOD
        assertEquals("Wood", Wood.WOOD.getName(), "WOOD should have name : Wood");

        // Check SHEEP
        assertEquals("Sheep", Sheep.SHEEP.getName(), "SHEEP should have name : Sheep");
        
        // Check WHEAT
        assertEquals("Wheat", Wheat.WHEAT.getName(), "WHEAT should have name : Wheat");

        // Check ORE
        assertEquals("Ore", Ore.ORE.getName(), "ORE should have name : Ore");

        // Check THIEF
        assertEquals("Thief", Thief.THIEF.getName(), "THIEF should have name : Thief");

        // Check SOLDIER
        assertEquals("Soldier", Soldier.SOLDIER.getName(), "SOLDIER should have name : Soldier");

        // Check SECRET_WEAPON
        assertEquals("Secret Weapon", SecretWeapon.SECRET_WEAPON.getName(), "SECRET_WEAPON should have name : Secret Weapon");
    }
}