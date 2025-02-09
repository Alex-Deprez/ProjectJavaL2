package action;

import gameUtil.building.*;
import java.util.ArrayList;
import java.util.Scanner;


//JAVADOC
public class ChooseBuilding {
    public static void usage() {
        System.out.println("Usage: input : value");
        System.out.println("  où value(int>0 and int<value max) correspond aux indices proposés pour chaque bâtiment");
    }

	// JAVADOC
    public static Building choose(ArrayList<Building> Building) {
        Scanner scanner = new Scanner(System.in);
        Building choosed = null;
        int indice = 0;
        while (choosed == null) {
            System.out.println("Entrez l'indice du bâtiment que vous voulez placez :");
            int i = 0;
            for(Building b : Building) {
                System.out.println(i + "-" + b.getName());
                i++;
            }
            String input = scanner.nextLine(); // Lire toute la ligne
            String[] parts = input.split(" "); // Séparer les valeurs par espace
            if (parts.length != 1) {
                ChoosePosition.usage();
            }
            try{
                indice = Integer.parseInt(parts[0]);
                if(indice<0 || indice >= Building.size()) {
                    ChooseBuilding.usage();
                }
                else {
                    choosed = Building.get(indice);
                }
            }
            catch (Exception e){
                ChooseBuilding.usage();
            }
        }
        return choosed;
    }
}

