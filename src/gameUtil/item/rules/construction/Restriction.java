package gameUtil.item.rules.construction;

import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.Position;

import javax.swing.*;

public interface Restriction {
    boolean isPlacementAllowed(Board board, Position position, ConqueringPlayer player) throws Exception;

    void consequence(Board board, Position position, ConqueringPlayer player);
}
