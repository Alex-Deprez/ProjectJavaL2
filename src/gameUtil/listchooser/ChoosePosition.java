package gameUtil.listchooser;

import gameUtil.listchooser.util.ScannerSingleton;
import util.Board;
import util.ConvertCoordinates;
import util.InvalidPositionException;
import util.Position;


import java.util.List;
import java.util.Scanner;


/**
 * Represent a class to make the player choose a position
 */
public class ChoosePosition {
	
	/**
	 * Send a message giving input indication
	 */
    protected static void usage() {
        System.out.println("Usage: input : <xAxis> <yAxis>");
        System.out.println(" où <xAxis>(int>0) et <yAxis>(int>0) correspondent aux coordonnées sur les axes x et y du plateau.");
    }

	/**
	 * Send a message indicating a problem in the given position
	 */
	protected static void badField() {
		System.out.println("La position choisie doit être une position non occupée");
	}

	protected static void demande() {
		System.out.println("Entrez les coordonnées (x, y) de la position souhaitée :");
	}
	
	protected static String[] read(){
        Scanner scanner = ScannerSingleton.getInstance();
        String input = scanner.nextLine(); // Lire toute la ligne
        String[] parts = input.split(" "); // Séparer les valeurs par espace
        return parts;
    }
	/**
	 * Make the player choose a position
	 * @param board the board we will use the given position on
	 * @return the position chose by the player
	 */
	public static Position choose(Board board) {
        
        Position position = null;
        
        while(position == null) {

	        demande();
	       
	        String[] parts = read();
		
	        if (parts.length != 2 && parts[0].length() == 1 && parts[1].length() == 1) {
	            System.out.println( parts[0].length());
				usage();
	        }

	        try {
	            char c = parts[0].charAt(0), d = parts[1].charAt(0);
				List<Integer> liste = ConvertCoordinates.toIntegers(c,d);
				int x = liste.get(0), y = liste.get(1);
	            if (board.getXAxis() > x && board.getYAxis() > y && x > -1 && y > -1 ) {
					position = new Position(x, y);
					if(condition(board, position)) {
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

	/**
	 * The condition that need to be fulfilled so the input is taken in consideration
	 * @param board the board of the game
	 * @param position the position given by the input
	 * @return boolean true if the condition is fulfilled false in the other case
	 * @throws InvalidPositionException the position is outside the grid
	 */
	protected static boolean condition(Board board, Position position) throws InvalidPositionException{
		return !board.getCellAt(position).fieldIsEmpty();
	}
	
}