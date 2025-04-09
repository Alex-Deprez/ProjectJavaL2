package gameUtil.listchooser;

import gameUtil.player.ConqueringPlayer;
import gameUtil.biome.Sea;
import util.Board;
import util.InvalidPositionException;
import util.Position;


/**
 * Represent a class to make the player choose a position
 */
public class ChoosePositionUpgrade extends ChoosePosition{
	
	/*public ChoosePositionUpgrade(ConqueringPlayer player) {
		super(player);
	}*/
	
	/**
	 * Send a message indicating a problem in the given position
	 */
	protected static void badField() {
		System.out.println("La position choisie doit être sur un batiment");
	}
	
	
	protected static boolean condition(Board board, Position position) throws InvalidPositionException{
		return board.getCellAt(position).getBiome() == Sea.INSTANCE;
	}
}
