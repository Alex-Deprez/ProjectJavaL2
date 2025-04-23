package action.builder.placementRule;

import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.Position;

public class DemeterRestriction implements Restriction {

    public DemeterRestriction() {}
    /**
     * Demeter got no restriction
     */
    @Override
    public boolean isPlacementAllowed(Board board, Position position, ConqueringPlayer player) {
        return true;
    }


}
