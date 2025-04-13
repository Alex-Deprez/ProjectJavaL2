package action;

import action.builder.Builder;
import gameUtil.building.Harbor;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Board;

import java.util.ArrayList;
import java.util.List;

public class Build extends Action {

    private final List<Builder> builders;
    private boolean allMap;
    private final boolean settingAllMap;

    public Build(String name, GameMap map, List<Builder> builders,boolean allMap) {
        super(name, map);
        this.builders = builders;
        this.allMap = allMap;
        this.settingAllMap = allMap;

    }

    public void execute(ConqueringPlayer player) {
        List<Builder> availableBuilders = getAvailableBuilders(player,map.getBoard());
        try {
            System.out.println(map.getBoard().displayableGrid());

        } catch (Exception e) {
            System.out.println(e);
        }

        InteractiveListChooser<Builder> chooser = new InteractiveListChooser<>();
        Builder chosenBuilder = chooser.choose("Voici les bâtiments que vous pouvez construire :", availableBuilders);
        if (chosenBuilder == null) {
            return;
        }
        chosenBuilder.execute(player, map);
    }

    /**
     * Filtre les builders disponibles selon les ressources et les positions valides et si le joueur peut placer sur son ile
     * .
     */
    public List<Builder> getAvailableBuilders(ConqueringPlayer player, Board board) {
        setAllMap(player);
        List<Builder> available = new ArrayList<>();
        for (Builder builder : builders) {
            if (builder.canExecute(board, player)) {
                if(this.allMap || (!this.allMap && !(player.nbFullIsland(this.map) == player.getConqueredIsland().size()))){
                    available.add(builder);
                }
            }
        }
        return available;
    }

    public void setAllMap(ConqueringPlayer player){
        if (player.haveBuilding(Harbor.INSTANCE) && !this.allMap){
            this.allMap = true;
        } else if (!player.haveBuilding(Harbor.INSTANCE) && this.allMap && !this.settingAllMap) {
            this.allMap = false;
        }
    }

    public boolean canExecute(ConqueringPlayer player) {
        if (getAvailableBuilders(player,this.map.getBoard()).size() == 0){
            return false;
        }
        for(Builder builder : builders) {
            if (builder.canExecute(map.getBoard(), player)) {
                return true;
            }
        }
        return false;
    }
}