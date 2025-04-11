package gameUtil.listchooser;


import gameUtil.biome.Sea;
import util.Board;
import util.InvalidPositionException;
import util.Position;


/**
 * Represent a class to make the player choose a position
 */
public class ChoosePositionField extends ChoosePosition{
	
	/**
	 * Send a message indicating a problem in the given position
	 */
	protected static void badField() {
		System.out.println("La position choisie pour ce bâtiment doit être sur un biome terrestre et sur une position non occupée par un autre bâtiment");
	}
	
	protected static void demande() {
		System.out.println("Entrez les coordonnées (x, y) pour placer le bâtiment :");
	}
	
	protected static boolean condition(Board board, Position position) throws InvalidPositionException{
		return board.getCellAt(position).getBiome() != Sea.INSTANCE && ChoosePosition.condition(board, position);
	}
	
}
