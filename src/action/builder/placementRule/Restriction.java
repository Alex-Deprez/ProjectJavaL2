package action.builder.placementRule;

import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.Position;

public interface Restriction {
    boolean isPlacementAllowed(Board board, Position position, ConqueringPlayer player) ;

    void consequence(Board board, Position position, ConqueringPlayer player);
}
