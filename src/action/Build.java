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

    /**
     * Create an entity Action for Build
     * @param name the name of the action that will be displayed in the action chooser
     * @param map the map of the game
     * @param builders the list of every different Build Action for each building
     * @param allMap the boolean that tell if the islands should be taken in consideration when building or not
     * settingAllMap will save the allMap condition for the whole game because allMap will change if the condition are fulfilled
     */
    public Build(String name, GameMap map, List<Builder> builders,boolean allMap) {
        super(name, map);
        this.builders = builders;
        this.allMap = allMap;
        this.settingAllMap = allMap;

    }

    /**
     * Execute the build action, the player chose a building to build on a given cell
     * @param player the player that will execute the action
     */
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
     * Filter the different available builder if the player got the resources, if the positions available allow it
     * and if the player can build on this island if there's rules for the islands
     * @param player the player that want to build
     * @param board the board of the game
     * @return the list of the available builders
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

    /**
     * Check if the game have rules for the islands and if there is,check if the player fulfilled the condition and change AllMap if so
     * @param player the actual player
     */
    public void setAllMap(ConqueringPlayer player){
        if (player.haveBuilding(Harbor.INSTANCE) && !this.allMap){
            this.allMap = true;
        } else if (!player.haveBuilding(Harbor.INSTANCE) && this.allMap && !this.settingAllMap) {
            this.allMap = false;
        }
    }

    /**
     * Check if there's available space and if at least one building can be made
     * @param player the player that will execute the action
     * @return boolean true if the conditions are fulfilled, false in the other case
     */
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