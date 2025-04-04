
package map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import gameUtil.biome.Sea;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Map;
import util.*;


class IslandDetectorTest {

    private Board board;
    private IslandDetector islandDetector;

    @BeforeEach
    void setUp() throws Exception {
        board = new Board(5, 5); 
        CreateMap createMap = new CreateMap();
        createMap.generateMap(board);
        islandDetector = new IslandDetector(board);
    }

    @Test
    void testIslandsDetected() {
        Map<String, List<Position>> islands = islandDetector.getIslands();
        assertNotNull(islands, "Islands map should not be null");
        assertFalse(islands.isEmpty(), "There should be at least one island detected");
    }

    @Test
    void testIslandNameForPosition() throws InvalidPositionException {
        Position pos;
        for(int i =0;i<board.getXAxis();i++){
            for(int j =0;j<board.getYAxis();j++){  
                pos = new Position(i,j);
                Cell cell = board.getGrid()[j][i];
                if(cell.getBiome() != Sea.INSTANCE){
                    String islandName = islandDetector.getIslandName(pos);
                    assertNotNull(islandName, "Island name should not be null for a land position");
                }
            }
        }
    }

    @Test
    void testNoIslandForSeaPosition() throws InvalidPositionException {
        Position seaPos = new Position(0, 0); 
        String islandName = islandDetector.getIslandName(seaPos);
        assertNull(islandName, "Island name should be null for a sea position");
    }

    @Test
    void testIslandSize() {
        Map<String, List<Position>> islands = islandDetector.getIslands();
        for (Map.Entry<String, List<Position>> entry : islands.entrySet()) {
            assertTrue(entry.getValue().size() > 1, "Each island should have more than one position");
        }
    }
}
