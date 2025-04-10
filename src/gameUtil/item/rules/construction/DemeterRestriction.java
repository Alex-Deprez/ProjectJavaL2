package gameUtil.item.rules.construction;

import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.Position;

public class DemeterRestriction implements Restriction {

    public DemeterRestriction() {}
    @Override
    public boolean isPlacementAllowed(Board board, Position position, ConqueringPlayer player) {
        return true;
    }

    @Override
    public void consequence(Board board, Position position, ConqueringPlayer player) {}
}
