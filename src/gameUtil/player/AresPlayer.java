package gameUtil.player;


/**
 * Represent a player made for the Ares game
 * This player got an objective based on Ares's objective possibilities
 * And a number of soldiers initialized to 30 
 */

// TODO start & finish class, based on the same pattern as demeter player
public class AresPlayer extends ConqueringPlayer{

    private int nbSoldiers;
    //Objective objective;

    /**
     * Constructs an Ares player with the specified name and start with 30 soldiers.
     * @param name the name of the player
     */
    public AresPlayer(String name){

        super(name);
        this.nbSoldiers = 30;
    }

    public int getNbSoldiers() {
        return nbSoldiers;
    }

    public void addSoldiers(int n) {
        this.nbSoldiers += n;
    }

    public void removeSoldiers(int n) {
        this.nbSoldiers -= n;
    }

    //getObjective

}