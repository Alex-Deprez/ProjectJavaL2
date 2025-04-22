package action.builder.placementRule;

import gameUtil.building.Harbor;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Board;
import util.InvalidPositionException;
import util.Position;
import static java.lang.System.exit;

public class AresRestriction implements Restriction {
    private final GameMap islandDetector;

    /**
     * Create the entity AresRestriction
     * @param islandDetector the islandDetector that can detect every islands
     */
    public AresRestriction(GameMap islandDetector) {
        this.islandDetector = islandDetector;
    }
    @Override
    /**
     * Check if the player can place on a new island based on if the player have a harbor and at least two buildings
     * on each conquered islands
     * @param board the board of the game
     * @param position the position where the player want to place
     * @param the player that want to place
     * @return boolean true if the condition are fulfilled
     */
    public boolean isPlacementAllowed(Board board, Position position, ConqueringPlayer player){
        //System.out.println(islandDetector.getIslands());
        String targetIsland = islandDetector.getIslandName(position);
        if (targetIsland == null) {
            return false;
        }
        try {
            if (player.hasBuiltOnIsland(targetIsland)) {
                return board.getCellAt(position).fieldIsEmpty();
            }
            if(player.haveBuilding(Harbor.INSTANCE) && player.haveMoreThanTwoBuildingsOnEachIsland()) {
                return true;
            }
        }
        catch (InvalidPositionException e) {
            return false;
        }
       return false;
    }
}
