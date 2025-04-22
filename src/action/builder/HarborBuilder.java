package action.builder;

import gameUtil.biome.Sea;
import gameUtil.building.Building;
import gameUtil.building.Harbor;
import gameUtil.cost.EntitiesCost;
import action.builder.placementRule.Restriction;
import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.InvalidPositionException;
import util.Position;
import java.util.List;

public class HarborBuilder extends Builder {

    public HarborBuilder(EntitiesCost<Building> entitiesCost, Restriction restriction) {
        super(entitiesCost,restriction);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return new Harbor(player);
    }
    public Building referenceEntity() {
        return Harbor.INSTANCE;
    }
    @Override
    public boolean canExecute(Board board, ConqueringPlayer player) {
        return getCost().isEnough(player.getInventory()) && hasValidBuildableTile(board) && canBePlaced(board);
    }

    /**
     * Check if the harbor can be placed (on the grid)
     * @param board the board of the game
     * @return boolean true if the conditions are fulfilled
     */
    private boolean canBePlaced(Board board) {
        int x, y = -1;
        Position position;
        boolean canPlace = false;
        while (y < board.getYAxis() && !canPlace) {
            y += 1;
            x = 0;
            while (x < board.getXAxis() && !canPlace) {
                position = new Position(x, y);
                x+=1;
                if(isValidPosition(board, position)){
                    canPlace = true;
                }
            }
        }
        return canPlace;
    }

    /**
     * Check if the harbor can be placed (sea near the given position)
     * @param board the board of the game
     * @param position the given position
     * @return boolean true if the conditions are fulfilled
     */
    private boolean hasSeaAround(Board board ,Position position) {
        List<Position> neighbours;
        neighbours = board.getNeighbours(position);
        try {
            for (Position neighbour : neighbours) {
                if (board.getCellAt(neighbour).getBiome() == Sea.INSTANCE) {
                    return true;
                }
            }
        }
        catch (InvalidPositionException e){}
        return false;
    }
    @Override
    /**
     * Check all condition of the harborBuilder
     * @param board the board of the game
     * @param position the given position
     * @return boolean true if the conditions are fulfilled
     */
    public boolean isValidPosition(Board board, Position position) {
        try{
            return board.getCellAt(position).fieldIsEmpty() && board.getCellAt(position).getBiome() != Sea.INSTANCE && hasSeaAround(board, position);
        }
        catch (InvalidPositionException e){
            return false;
        }

    }
}
