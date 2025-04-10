package gameUtil.player;


import action.Action;
import action.Build;
import action.BuildWithRestriction;
import gameUtil.item.Soldier;

import java.util.ArrayList;
import java.util.List;

/**
 * Represent a player made for the Ares game
 * This player got an objective based on Ares's objective possibilities
 * And a number of soldiers initialized to 30 
 */

// TODO start & finish class, based on the same pattern as demeter player
public class AresPlayer extends ConqueringPlayer{

    /**
     * Constructs an Ares player with the specified name and start with 30 soldiers.
     * @param name the name of the player
     */
    public AresPlayer(String name, List<Action> actions){
        super(name);
        this.actions = actions;
        this.addItem(Soldier.INSTANCE, 30);
    }

    public List<Action> actualizeActions() throws Exception {
        List<Action> actionCanDo = new ArrayList<>();
        for(Action action : this.actions){
            if (action.canExecute(this)){
                actionCanDo.add(action);
            }
        }
        /*
        if(this.getHaveHarbord()){
            actionCanDo.removeIf(action -> action instanceof BuildWithRestriction);
        }
        else{
            actionCanDo.removeIf(action -> action instanceof Build);
        }*/
        return actionCanDo;
    }

    //getObjective

}