package action;

import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.ListChooser;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Board;
import util.Cell;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Build extends Action {

    private final List<Builder> builders;

    public Build(String name, GameMap map, List<Builder> builders) {
        super(name, map);
        this.builders = builders;

    }

    public void execute(ConqueringPlayer player) {
        List<Builder> availableBuilders = getAvailableBuilders(player, map.getBoard());
        try {

            System.out.println(map.getBoard().displayableGrid());

        } catch (Exception e) {
            System.out.println(e);
        }

        if (availableBuilders.isEmpty()) {
            System.out.println("Aucun bâtiment ne peut être construit pour le moment.");
            return;
        }

        InteractiveListChooser<Builder> chooser = new InteractiveListChooser<>();
        Builder chosenBuilder = chooser.choose("Voici les bâtiments que vous pouvez construire :", availableBuilders);

        boolean done = false;
        while(!done){
            try {
                chosenBuilder.execute(player, map.getBoard());
                done = true;
            } catch (Exception e) {
                System.out.println("Erreur lors de la construction : " + e.getMessage() + " Veuillez reessayer");
            }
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
            if (builder.canExecute(map.getBoard(), player)) {
                return true;
            }
        }
        return false;
    }
}