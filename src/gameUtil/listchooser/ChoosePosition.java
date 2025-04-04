package gameUtil.listchooser;

import gameUtil.listchooser.util.ScannerSingleton;
import gameUtil.player.ConqueringPlayer;
import gameUtil.biome.Sea;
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
	
	private ConqueringPlayer player;
	
	public ChoosePosition(ConqueringPlayer player) {
		this.player = player;
	}
	
	/**
	 * Send a message giving input indication
	 */
    protected void usage() {
        System.out.println("Usage: input : <xAxis> <yAxis>");
        System.out.println(" où <xAxis>(int>0) et <yAxis>(int>0) correspondent aux coordonnées sur les axes x et y du plateau.");
    }

	/**
	 * Send a message indicating a problem in the given position
	 */
	protected void badField() {
		System.out.println("La position choisie pour ce bâtiment doit être sur un biome terrestre et sur une position non occupé par un autre bâtiment");
	}
	
	protected String[] read(){
        Scanner scanner = ScannerSingleton.getInstance();
        String input = scanner.nextLine(); // Lire toute la ligne
        String[] parts = input.split(" "); // Séparer les valeurs par espace
        return parts;
    }
	/**
	 * Make the player choose a position
	 * @param board the board we will use the given position on
	 * @return the position choosed by the player
	 */
	public Position choose(Board board) {
        
        Position position = null;
        
        while(position == null) {

	        System.out.println("Entrez les coordonnées (x, y) pour placer le bâtiment :");
	       
	        String[] parts = read();
			
	        if (parts.length != 2 && parts[0].length() == 1 && parts[1].length() == 1) {
	            System.out.println( parts[0].length());
				this.usage();
	        }

	        try {
	            char c = parts[0].charAt(0), d = parts[1].charAt(0);
				List<Integer> liste = ConvertCoordinates.toIntegers(c,d);
				int x = liste.get(0), y = liste.get(1);
	            if (board.getXAxis() > x && board.getYAxis() > y && x > -1 && y > -1 ) {
					position = new Position(x, y);
					if(this.condition(board, position)) {
						position = null;
						this.badField();
					}
				}
				else {
					this.usage();
				}
	        }
	        catch (Exception e) {
	        	this.usage();
	        }
        }
        return position;
    }
	
	protected boolean condition(Board board, Position position) throws InvalidPositionException{
		return board.getCellAt(position).getBiome() == Sea.INSTANCE || !board.getCellAt(position).fieldIsEmpty();
	}
	
	protected List<Integer> convertLetterCoordinates(char x, char y){
		
	}
}