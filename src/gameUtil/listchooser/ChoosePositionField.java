package gameUtil.listchooser;


import gameUtil.biome.Sea;
import util.Board;
import util.ConvertCoordinates;
import util.InvalidPositionException;
import util.Position;

import java.util.List;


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

	/**
	 * Ask to give the coordinates of a non-occupied cell
	 * @param board the board of the game
	 * @return Position the position given as an input
	 */
	public static Position choose(Board board) {

		Position position = null;

		while(position == null) {

			demande();

			String[] parts = read();

			if (parts.length != 2 || parts[0].length() != 1 || parts[1].length() != 1) {
				System.out.println( parts[0].length());
				usage();
				continue;
			}

			try {
				char c = parts[0].charAt(0), d = parts[1].charAt(0);
				List<Integer> liste = ConvertCoordinates.toIntegers(c,d);
				int x = liste.get(0), y = liste.get(1);
				if (board.getXAxis() > x && board.getYAxis() > y && x > -1 && y > -1 ) {
					position = new Position(x, y);
					if(!condition(board, position)) {
						position = null;
						badField();
					}
				}
				else {
					usage();
				}
			}
			catch (Exception e) {
				usage();
			}
		}
		return position;
	}
	
	protected static void demande() {
		System.out.println("Entrez les coordonnées (x, y) pour placer le bâtiment :");
	}

	/**
	 * Check if the biome is not a sea and if the position fulfill the condition of ChoosePosition
	 * @param board the board of the game
	 * @param position the position given by the input
	 * @return boolean true if the condition is fulfilled false in the other case
	 * @throws InvalidPositionException the given position is outside the grid
	 */
	protected static boolean condition(Board board, Position position) throws InvalidPositionException{
		return board.getCellAt(position).getBiome() != Sea.INSTANCE && !ChoosePosition.condition(board, position);
	}
	
}
