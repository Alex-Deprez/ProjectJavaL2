package gameUtil.player;



/**
 * Represent a player made for the Demeter game
 * This player got an objective based on Demeter's objective possibilities
 * And a number of points initialized to 0 and gain points if the player place a building or conquer islands 
 */

public class DemeterPlayer extends ConqueringPlayer{

   

    //Objective objective;
    int nbPoints;

    /**
     * Constructs a Demeterplayer with the specified name and put the number of points to 0.
     * @param name the name of the player
     */
    public DemeterPlayer(String name){
        super(name);
        this.nbPoints = 0;
    }

    //getObjectives

    /**
     * Return the number of points of the plaer
     * @return the player's points
     */
    public int getNbPoints(){
        return this.nbPoints;

    }

}