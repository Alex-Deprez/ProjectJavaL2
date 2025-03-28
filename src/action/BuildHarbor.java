package action;

import gameUtil.biome.Sea;
import gameUtil.building.Harbor;
import util.Board;
import util.Direction;
import util.InvalidPositionException;
import util.Position;

import java.util.Arrays;
import java.util.List;

/**
 * Represents an action if a harbor can be place in the game.
 * The harbor can only be placed on an empty cell adjacent to the sea.
 */
public class BuildHarbor {

    /**
     * Singleton instance of BuildHarbor.
     */
    public static final BuildHarbor INSTANCE = new BuildHarbor();

    /**
     * Checks if a harbor can be placed at the given position on the board.
     * A harbor can only be placed on an empty cell adjacent to a sea biome.
     *
     * @param board    the game board
     * @param position the position to check
     * @return true if a harbor can be placed at the given position, false otherwise
     */
    public boolean canPlaceAt(Board board, Position position) {
        List<Direction> directions = Arrays.asList(Direction.N, Direction.S, Direction.W, Direction.E);
        Position newPosition;
        try{
            if(board.getCellAt(position).fieldIsEmpty()) {
                for (Direction direction : directions) {
                    newPosition = new Position(position.getX() + direction.getDeltaX(), position.getY() + direction.getDeltaY());
                    try {
                        if (board.getCellAt(newPosition).getBiome() == Sea.INSTANCE) {
                            return true;
                        }
                    }
                    catch (Exception e) {
                    }
                }
            }
        }
        catch (InvalidPositionException e) {}
        return false;
    }

    /**
     * Determines if a harbor can be placed anywhere on the board.
     * The method iterates through the board to find a valid position for the harbor.
     *
     * @param board the game board
     * @return true if a harbor can be placed anywhere on the board, false otherwise
     */
    public boolean canBePlaced(Board board) {
        int x, y = -1;
        Position position;
        boolean canPlace = false;
        while (y < board.getYAxis() && !canPlace) {
            y += 1;
            x = 0;
            while (x < board.getXAxis() && !canPlace) {
                position = new Position(x, y);
                x+=1;
                if(canPlaceAt(board, position)){
                    return true;
                };
            }
        }
        return canPlace;
    }
}
