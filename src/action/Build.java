package action;

import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.Cell;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Build extends Action {

    private final List<Builder> builders;
    private final EntitiesCost<Building> entitiesCost;

    public Build(String name, Board board, List<Builder> builders, EntitiesCost<Building> entitiesCost) {
        super(name, board);
        this.builders = builders;
        this.entitiesCost = entitiesCost;
    }

    public void execute(ConqueringPlayer player) {
        List<Builder> availableBuilders = getAvailableBuilders(player, board);

        if (availableBuilders.isEmpty()) {
            System.out.println("Aucun bâtiment ne peut être construit pour le moment.");
            return;
        }

        System.out.println("Voici les bâtiments que vous pouvez construire :");
        for (int i = 0; i < availableBuilders.size(); i++) {
            Builder builder = availableBuilders.get(i);
            try {
                System.out.println(i + ". " + entitiesCost.stringCost(builder.referenceEntity()));
            } catch (Exception e) {
                System.out.println(i + ". " + builder.referenceEntity().getName());
            }
        }

        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        while (choice < 0 || choice >= availableBuilders.size()) {
            System.out.print("Choisissez le numéro du bâtiment à construire : ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1;
            }
        }

        Builder chosenBuilder = availableBuilders.get(choice);
        try {
            chosenBuilder.execute(player, board);
        } catch (Exception e) {
            System.out.println("Erreur lors de la construction : " + e.getMessage());
        }
    }

    /**
     * Filtre les builders disponibles selon les ressources et les positions valides.
     */
    public List<Builder> getAvailableBuilders(ConqueringPlayer player, Board board) {
        List<Builder> available = new ArrayList<>();
        for (Builder builder : builders) {
            if (builder.canExecute(board, player)) {
                available.add(builder);
            }
        }
        return available;
    }

    public boolean canExecute(ConqueringPlayer player) {
        for(Builder builder : builders) {
            if (builder.canExecute(board, player)) {
                return true;
            }
        }
        return false;
    }
}
