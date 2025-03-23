package action;

import gameUtil.biome.Sea;
import gameUtil.building.Harbor;
import util.Board;
import util.Direction;
import util.InvalidPositionException;
import util.Position;

import java.util.List;

public class BuildHarbor  {

    public static final BuildHarbor INSTANCE = new BuildHarbor();

    public boolean canPlaceAt(Board board, Position position) {
        Position newPosition;
        try{
            if(board.isEmpty(position)) {
                for (Direction direction : Direction.values()) {
                    newPosition = new Position(position.getX() + direction.getDeltaX(), position.getY() + direction.getDeltaX());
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
                canPlace = canPlaceAt(board, position);
            }
        }
        return canPlace;
    }
}
