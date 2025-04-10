package gameUtil.listchooser;

import gameUtil.player.ConqueringPlayer;

import java.util.List;

import gameUtil.biome.Sea;
import util.Board;
import util.ConvertCoordinates;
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
	
	protected static void demande() {
		System.out.println("Entrez les coordonnées (x, y) pour ameliorer le bâtiment :");
	}
	
	protected static boolean condition(Board board, Position position) throws InvalidPositionException{
		return board.getCellAt(position).getBiome() == Sea.INSTANCE || board.getCellAt(position).fieldIsEmpty();
	}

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
	
}
