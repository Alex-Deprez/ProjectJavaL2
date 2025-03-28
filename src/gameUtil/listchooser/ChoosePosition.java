package gameUtil.listchooser;

import gameUtil.listchooser.util.ScannerSingleton;
import gameUtil.biome.Sea;
import util.Board;
import util.Position;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;


/**
 * Represent a class to make the player choose a position
 */
public class ChoosePosition {

	/**
	 * Send a message giving input indication
	 */
    public static void usage() {
        System.out.println("Usage: input : <xAxis> <yAxis>");
        System.out.println(" où <xAxis>(int>0) et <yAxis>(int>0) correspondent aux coordonnées sur les axes x et y du plateau.");

    }

	/**
	 * Send a message indicating a problem in the given position
	 */
	public static void badField() {
		System.out.println("La position choisie pour ce bâtiment doit être sur un biome terrestre et sur une position non occupé par un autre bâtiment");
	}
	public static String[] read(){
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
	public static Position choose(Board board) {
        
        Position position = null;
        
        while(position == null) {

	        System.out.println("Entrez les coordonnées (x, y) pour placer le bâtiment :");
	       
	        String[] parts = read();
			
	        if (parts.length != 2 && parts[0].length() == 1 && parts[1].length() == 1) {
	            System.out.println( parts[0].length());
				ChoosePosition.usage();
	        }

	        try {
				int x = -1,y = -1;
	            char c = parts[0].charAt(0);
				char d = parts[1].charAt(0);
				List<Integer> liste = Arrays.asList((int) c,(int) d); // Convertir en entier
				for(int i = 0; i < 2; i++) {
					if(liste.get(i)>=65 && liste.get(i)<=90) {
						liste.set(i,liste.get(i) - 65);
					}
					if(liste.get(i)>=97 && liste.get(i)<=122) {
						liste.set(i,liste.get(i) - 97 + 26);
					}
				}
				x = liste.get(0);
				y = liste.get(1);
	            if (board.getXAxis() > x && board.getYAxis() > y && x > -1 && y > -1 ) {
					position = new Position(x, y);
					if(!board.getCellAt(position).fieldIsEmpty() || board.getCellAt(position).getBiome() ==Sea.INSTANCE) {
						position = null;
						ChoosePosition.badField();
					}
				}
				else {
					ChoosePosition.usage();
				}
	        }
	        catch (Exception e) {
	            ChoosePosition.usage();
	        }
        }
        return position;
    }
}
