package gameUtil.player;

import action.*;
import gameUtil.building.Harbor;

import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.abs;

// FIXME
// TODO finish class
/**
 * Represent a player made for the Demeter game
 * This player got an objective based on Demeter's objective possibilities
 * And a number of points initialized to 0 and gain points if the player place a building or conquer islands 
 */
public class DemeterPlayer extends ConqueringPlayer{
	
	//Objective objective;
    int nbPoints;
    private List<Action> actions;
    /**
     * Constructs a Demeter player with the specified name and put the number of points to 0.
     * @param name the name of the player
     */
    public DemeterPlayer(String name,List<Action> actions){
        super(name);
        this.nbPoints = 0;
        this.actions = actions;
    }

    /**
     * Return the number of points of the plaer
     * @return the player's points
     */
    public int getNbPoints(){
        return this.nbPoints;

    }

    /**
     * Adds point to the player.
     * The number of point added cannot be negative.
     * @param nb the number of point to add
     */
    public void addPoints(int nb) {
        this.updatePoints(abs(nb));
    }

   /**
     * Removes point from the Player .
     * The number of point removed cannot be negative.
     * @param nb the number of Point to remove
     */
    public void removePoints(int nb) {
        this.updatePoints(-abs(nb));
    }

    /**
     * Updates the number of point of player.
     * @param nb the number of point to update (can be positive or negative)
     */
    private void updatePoints(int nb) {
        this.nbPoints += nb;
    }

    public List<Action> actualizeActions() throws Exception {
        List<Action> actionCanDo = new ArrayList<>();
        for(Action action : this.actions){
            if (action.canExecute(this)){
                actionCanDo.add(action);
            }
        }
        if(this.haveBuilding(Harbor.INSTANCE)){
            actionCanDo.removeIf(action -> action.getClass() == Exchange.class);
        }
        else{
            actionCanDo.removeIf(action -> action.getClass() == ExchangeWithHarbor.class);
        }
        return actionCanDo;
    }

}