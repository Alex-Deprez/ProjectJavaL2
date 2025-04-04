
package gameUtil.cost;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import gameUtil.item.Item;
import gameUtil.item.Ore;

import static org.junit.jupiter.api.Assertions.*;





class CostTest {

    @Test
    void testConstructorWithEmptyMap() {
        Cost cost = new Cost();
        assertTrue(cost.isEmpty(), "Cost should be empty when initialized with no parameters.");
    }

    @Test
    void testConstructorWithNonEmptyMap() {
        Map<Item, Integer> requirements = new HashMap<>();
        Item item = Ore.INSTANCE; 
        requirements.put(item, 5);

        Cost cost = new Cost(requirements);
        assertFalse(cost.isEmpty(), "Cost should not be empty when initialized with a non-empty map.");
        assertEquals(5, cost.getItemQuantity(item), "Item quantity should match the value in the map.");
    }

    @Test
    void testGetRequirements() {
        Map<Item, Integer> requirements = new HashMap<>();
        Item item = Ore.INSTANCE; 
        requirements.put(item, 3);

        Cost cost = new Cost(requirements);
        assertEquals(requirements, cost.getRequirements(), "getRequirements should return the correct map.");
    }

    @Test
    void testIsEmpty() {
        Cost cost = new Cost();
        assertTrue(cost.isEmpty(), "Cost should be empty when no items are added.");

        Map<Item, Integer> requirements = new HashMap<>();
        Item item = Ore.INSTANCE; 
        requirements.put(item, 3);

        Cost cost2 = new Cost(requirements);
        assertFalse(cost2.isEmpty(), "Cost should not be empty after adding an item.");
    }
}