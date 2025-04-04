package action;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import gameUtil.cost.ADRequirements;
import gameUtil.cost.Cost;
import gameUtil.cost.EntitiesCost;
import gameUtil.item.Consumable;
import gameUtil.item.Ore;
import gameUtil.item.SecretWeapon;
import gameUtil.item.Thief;
import gameUtil.item.Wheat;
import gameUtil.item.Wood;
import gameUtil.player.ConqueringPlayer;
import gameUtil.player.DemeterPlayer;

public class BuyTest {
    ConqueringPlayer player;
    Buy buy;;
    @BeforeEach
    public void before() {
        EntitiesCost<Consumable> costOfItems = new EntitiesCost<Consumable>();
        costOfItems.addCost(SecretWeapon.INSTANCE, new Cost(ADRequirements.SECRET_WEAPON.get()));
        costOfItems.addCost(Thief.INSTANCE, new Cost(ADRequirements.THIEF.get()));

        player = new DemeterPlayer("Alice",null);
        buy = new Buy("Buy", costOfItems);
    }

    @Test
    public void goodCreationTestsBuy(){
        assertEquals("Buy", buy.getName());
    }

    @Test
    public void testCanExecute() throws Exception {
        assertFalse(buy.canExecute(player));
        player.addItem(Ore.INSTANCE, 1);
        assertFalse(buy.canExecute(player));
        player.addItem(Wheat.INSTANCE, 2);
        assertFalse(buy.canExecute(player));
        player.addItem(Wood.INSTANCE, 2);
        assertTrue(buy.canExecute(player));
    }
}
