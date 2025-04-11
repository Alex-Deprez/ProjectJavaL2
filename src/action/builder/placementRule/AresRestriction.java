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

    public AresRestriction(GameMap islandDetector) {
        this.islandDetector = islandDetector;
    }
    @Override
    public boolean isPlacementAllowed(Board board, Position position, ConqueringPlayer player){
        System.out.println(islandDetector.getIslands());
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

    public void consequence(Board board, Position position, ConqueringPlayer player)  {
        try{
            player.conquer(board.getCellAt(position).getBuilding().generiqueInstance(),position,islandDetector.getIslandName(position));
        }
        catch(InvalidPositionException e){
            System.out.println("Invalid position, problème majeur fin de partie");
            exit(1);
        }
    }
}
