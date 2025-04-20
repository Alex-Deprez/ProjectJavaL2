package action.builder.placementRule;

import gameUtil.building.Farm;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Board;
import util.Position;
import static org.junit.jupiter.api.Assertions.*;

public class AresRestrictionTest {

    private GameMap gameMap;
    private Board board;
    private AresRestriction restriction;
    private ConqueringPlayer player;

    @BeforeEach
    public void setUp() throws Exception {
        gameMap = new GameMap(5, 5);
        board = gameMap.getBoard();
        restriction = new AresRestriction(gameMap);

        // Classe anonyme pour ConqueringPlayer, car c'est une classe abstraite
        player = new ConqueringPlayer("TestPlayer") {
            @Override
            public void changeRessourceNeeded() {
                // Rien à faire ici pour ce test
            }
        };

        String islandName = gameMap.getIslands().keySet().iterator().next();
        Position pos1 = gameMap.getIslands().get(islandName).get(0);
        Position pos2 = gameMap.getIslands().get(islandName).get(1);

        player.conquer(Farm.INSTANCE, pos1, islandName);
        player.conquer(Farm.INSTANCE, pos2, islandName);
    }

    @Test
    public void testPlacementAllowed() {
        String islandName = gameMap.getIslands().keySet().iterator().next();
        Position testPosition = gameMap.getIslands().get(islandName).getFirst();

        boolean result = restriction.isPlacementAllowed(board, testPosition, player);
        assertTrue(result, "Le placement devrait être autorisé car le joueur a déjà construit sur l'île.");
        Position seaPos = findSeaPosition();
        assertNotNull(seaPos, "Aucune position en mer trouvée !");
        result = restriction.isPlacementAllowed(board, seaPos, player);
        assertFalse(result, "Le placement devrait être refusé sur une position non reliée à une île.");
    }


    private Position findSeaPosition() {
        for (int i = 0; i < board.getXAxis(); i++) {
            for (int j = 0; j < board.getYAxis(); j++) {
                Position p = new Position(i, j);
                try {
                    if (gameMap.getBoard().getCellAt(p).getBiome().getName().equals("Sea")) {
                        return p;
                    }
                } catch (Exception ignored) {}
            }
        }
        return null;
    }
}
