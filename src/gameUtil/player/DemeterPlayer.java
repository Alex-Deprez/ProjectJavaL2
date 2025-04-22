package gameUtil.player;

import action.*;
import gameUtil.building.Harbor;

import java.util.List;


/**
 * Represent a player made for the Demeter game
 * This player got an objective based on Demeter's objective possibilities
 * And a number of points initialized to 0 and gain points if the player place a building or conquer islands 
 */
public class DemeterPlayer extends ConqueringPlayer{
	

   
    private int ressourceNeededForExchange;
    /**
     * Constructs a Demeter player with the specified name and put the number of points to 0.
     * @param name the name of the player
     */
    public DemeterPlayer(String name,List<Action> actions){
        super(name);
        this.actions = actions;
        this.ressourceNeededForExchange = 3;
    }

    /**
     * Will change the number of ressource needed for an exchange if the player have an harbor
     */
    public void changeRessourceNeeded(){
        if (this.haveBuilding(Harbor.INSTANCE)){
            this.ressourceNeededForExchange = 2;

        }
    }

    /**
     * get the number of resource needed for an exchange
     * @return int the amount of resources needed
     */
    public int getRessourceNeededForExchange(){
        return this.ressourceNeededForExchange;
    }

}