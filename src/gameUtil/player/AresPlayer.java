package gameUtil.player;

/**
 * Represent a player made for the Ares game
 * This player got an objective based on Ares's objective possibilities
 * And a number of soldiers initialized to 30 
 */

public class AresPlayer extends ConqueringPlayer{

    //Objective objective;
    int nbSoldiers;

    /**
     * Constructs an Aresplayer with the specified name and start with 30 soldiers.
     * @param name the name of the player
     */
    public AresPlayer(String name){
        super(name);
        this.nbSoldiers = 30;
    }

    //getObjectives
    /**
     * Return the number of soldiers of the player
     * @return the player's soldiers
     */
    public int getNbSoldiers(){
        return this.nbSoldiers;

    }

}