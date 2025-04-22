package gameUtil.listchooser;
import gameUtil.item.Soldier;
import gameUtil.listchooser.util.ScannerSingleton;
import gameUtil.player.ConqueringPlayer;

import java.util.Scanner;


/**
 * Represent a class to make the player choose a position
 */
public class ChooseAmountArmy {

	/**
	 * Send a message giving input indication
	 */
    public static void usage() {
        System.out.println("Usage: input : <amount>");
        System.out.println(" où <amount>(int) correspond au nombre voulu de l'objet");

    }

	/**
	 * Send a message indicating a problem in the given position
	 */
	public static void tooMany() {
		System.out.println("Le nombre choisi est trop grand par rapport à ce que vous pouvez prendre");
	}
	public static String[] read(){
        Scanner scanner = ScannerSingleton.getInstance();
        String input = scanner.nextLine(); // Lire toute la ligne
        String[] parts = input.split(" "); // Séparer les valeurs par espace
        return parts;
    }
	/**
	 * Make the player choose an amount
	 * @param player the player that will choose an amount
	 * @return the amount chosen by the player
	 */
	public  int choose(ConqueringPlayer player) {
        int amount = -1 ;
        while(amount == -1) {

	        System.out.println("Entrez le nombre voulu:");
	       
	        String[] parts = read();
			
	        if (parts.length != 1) {
	            ChooseAmountArmy.usage();
	        }


			int x = Integer.parseInt(parts[0]); // Convertir en entier
			if (player.getInventory().get(Soldier.INSTANCE) >= x ) {
				amount = x;
			}
			else{
				ChooseAmountArmy.tooMany();
			}


        }
        return amount;
    }

	/**
	 * Choose a random amount of soldiers
	 * @param player the player that will add Soldiers
	 * @return int the number of soldiers added
	 */
	public int chooseRandom(ConqueringPlayer player) {
        
		int amount = (int)(Math.random() * player.getInventory().get(Soldier.INSTANCE)) + 1 ; 
		return amount;


    }
    
}
