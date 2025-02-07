package action;
import com.sun.jdi.InvalidTypeException;
import org.junit.platform.console.shadow.picocli.CommandLine;
import util.InvalidPositionException;
import util.Position;

import java.util.Scanner;

public class ChoosePosition {
    public static void usage() {
        System.out.println("Usage: input : <xAxis> <yAxis>");
        System.out.println("  où <xAxis>(int>0) et <yAxis>(int>0) correspondent aux coordonees sur les axes x et y du plateau.");
    }

    public static Position choose() {
        Scanner scanner = new Scanner(System.in);
        Position pos = null;
        
        while(pos == null) {

	        System.out.println("Entrez les coordonnées (x, y) pour placer le bâtiment :");
	        String input = scanner.nextLine(); // Lire toute la ligne
	        String[] parts = input.split(" "); // Séparer les valeurs par espace
	
	        if (parts.length != 2) {
	            ChoosePosition.usage();
	        }
	
	        try {
	            int x = Integer.parseInt(parts[0]); // Convertir en entier
	            int y = Integer.parseInt(parts[1]);
	            pos = new Position(x, y);
	            scanner.close();
	        }
	        catch (Exception e) {
	            ChoosePosition.usage();
	        }
        }
        return pos;
    }
}
