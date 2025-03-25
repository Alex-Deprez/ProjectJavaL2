package gameUtil.building;

import gameUtil.biome.Sea;
import gameUtil.player.*;
import util.Board;
import util.Direction;
import util.InvalidPositionException;
import util.Position;

import java.util.Arrays;
import java.util.List;


/**
 * Represents a Harbor building in the game.
 * A Harbor has a default harvest rate of 0.
 */
public class Harbor extends Building {
    
    private static final int DEFAULT_HARVEST_RATE = 1;
    private static final String DEFAULT_NAME = "Harbor";
    public static final Harbor INSTANCE = new Harbor(null); 

    /**
     * Constructs a Harbor building for the specified player.
     * @param player the player who owns the Harbor
     */
    public Harbor(Player player) {
        super(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE);
    }

	// JAVADOC
    public Harbor newInstanceOf(ConqueringPlayer player) {
        player.setIsAI(true);
        return new Harbor(player);
    }

    public Harbor generiqueInstance() {
        return INSTANCE;
    }
    
    /**
     * Upgrades the Harbor. In this case, the Harbor cannot be upgraded.
     * @return the current instance of the Harbor (no upgrade occurs)
     */
    public Harbor upgrade() {
        return this;
    }

    public static boolean seaAround(Board board, Position pos){
        List<Direction> directions = Arrays.asList(Direction.N, Direction.S, Direction.W, Direction.E);
        for(Direction dir : directions){
            Position pos2 = new Position(pos.getX() + dir.getDeltaX(),pos.getY() + dir.getDeltaY());
            if(board.isInGrid(pos2)){
                try {
                    if (board.getCellAt(pos2).getBiome() == Sea.INSTANCE) {
                        return true;
                    }
                } catch (InvalidPositionException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return false;
    }
}