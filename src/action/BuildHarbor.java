package action;

import gameUtil.biome.Sea;
import gameUtil.building.Harbor;
import util.Board;
import util.Direction;
import util.InvalidPositionException;
import util.Position;

import java.util.Arrays;
import java.util.List;

public class BuildHarbor  {

    public static final BuildHarbor INSTANCE = new BuildHarbor();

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
                    catch (Exception _) {
                    }
                }
            }
        }
        catch (InvalidPositionException _) {}
        return false;
    }
    public boolean canBePlaced(Board board) throws InvalidPositionException {
        int x, y= -1 ;
        Position position;
        boolean canPlace = false;
        while (y < board.getYAxis() && !canPlace) {
            y += 1;
            x = 0;
            while(x < board.getXAxis() && !canPlace) {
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
