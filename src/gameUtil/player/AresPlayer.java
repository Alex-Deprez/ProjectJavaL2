package gameUtil.player;


import action.Action;

import gameUtil.item.Soldier;

import java.util.ArrayList;
import java.util.List;

/**
 * Represent a player made for the Ares game
 * This player got an objective based on Ares's objective possibilities
 * And a number of soldiers initialized to 30 
 */

public class AresPlayer extends ConqueringPlayer{
    private int ressourceNeededForExchange;
    /**
     * Constructs an Ares player with the specified name and start with 30 soldiers.
     * @param name the name of the player
     */
    public AresPlayer(String name, List<Action> actions){
        super(name);
        this.actions = actions;
        this.addItem(Soldier.INSTANCE, 30);
        this.ressourceNeededForExchange = 3;
    }


    public void changeRessourceNeeded(){
        this.ressourceNeededForExchange = 3;
    }

    /**
     * get the number of resource needed for an exchange
     * @return int the amount of resources needed
     */
    public int getRessourceNeededForExchange(){
        return this.ressourceNeededForExchange;
    }
}