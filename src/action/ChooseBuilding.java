package action;

import gameUtil.building.*;
import util.Position;

import java.util.ArrayList;
import java.util.Scanner;
import util.*;
import action.Build;


/**
 * Represent a class to make the player choose a building
 */
public class ChooseBuilding {

    /**
     * Send a message giving input indication
     */
    public static void usage() {
        System.out.println("Usage: input : value");
        System.out.println("  où value(int>0 and int<value max) correspond aux indices proposés pour chaque bâtiment");
    }
    public static void usage2() {
        System.out.println("Wrong placing");
        System.out.println("The harbor must be set near the sea");
    }

    /**
     * Make the player choose between buildings from a list
     * @param Building the list of building that can be choosen
     * @return the building choosed
     */
    public static Position choose(ArrayList<Building> Building,Board board) {
        Scanner scanner = new Scanner(System.in);
        Building choosed = null;
        Position position = null;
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
                    position = ChoosePosition.choose(board);
                    if((choosed == Harbor.INSTANCE) && !(Harbor.seaAround(board,position)) && board.getCellAt(position).fieldIsEmpty()){
                        choosed = null;
                        position = null;
                        ChooseBuilding.usage2();
                    }
                    else{
                        board.getCellAt(position).setBuilding(choosed);
                    }

                }
            }
            catch (Exception e){
                ChooseBuilding.usage();
            }

        }
        return position;
    }
}

