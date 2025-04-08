package action;

import gameUtil.building.Army;
import gameUtil.building.Farm;
import gameUtil.item.*;
import gameUtil.player.ConqueringPlayer;
import gameUtil.player.DemeterPlayer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Position;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StealTest {
    List<DemeterPlayer> listeJoueurs;
    Steal action;
    @BeforeEach
    public void before() {
        listeJoueurs = new ArrayList<DemeterPlayer>();
        listeJoueurs.add(new DemeterPlayer("Alice",null));
        listeJoueurs.add(new DemeterPlayer("Bob",null));
        listeJoueurs.add(new DemeterPlayer("Charlie",null));
        ArrayList<Resource> ResourcesInGame = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Wheat.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE));
        action = new Steal("steal", listeJoueurs,ResourcesInGame);
    }

    @Test
    public void goodCreationTestSteal(){assertEquals("steal", action.getName());}

    @Test
    public void testCanExecute() throws Exception {
        assertFalse(action.canExecute(listeJoueurs.get(0)));
        listeJoueurs.get(0).addItem(Thief.INSTANCE, 1);
        assertTrue(action.canExecute(listeJoueurs.get(0)));
        listeJoueurs.get(0).removeItem(Thief.INSTANCE, 1);
        assertFalse(action.canExecute(listeJoueurs.get(0)));

    }

}
