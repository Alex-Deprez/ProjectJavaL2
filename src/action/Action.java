package action;

import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import gameUtil.player.Player;
import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.InvalidPositionException;
import util.Position;




/**
 * Represent an action in the game
 * The Action will be used by Players to interact in the game in many ways
 */
public abstract class Action {

    private final String name;
    protected Board board;

    /**
     * Create an Action with a name
     *
     * @param name the name of the Action
     */
    public Action(String name, Board board) {
        this.name = name;
        this.board = board;
    }

    /**
     * Get the name of the action
     *
     * @return the name of the Action
     */
    public String getName() {
        return this.name;
    }

    /**
     * Will execute the Action
     *
     *
     * @param player the player that will execute the action
     * @throws Exception based on what the Action is about (action with consequences on the board can give an InvalidPositionException)
     */
    public abstract void execute(ConqueringPlayer player) throws Exception;


    /**
     * Checks if the player can execute the Action
     * @param player the player that will execute the action
     * @return true if possible, false otherwise
     * @throws Exception based on what the Action is about (action with consequences on the board can give an InvalidPositionException)
     */
    public abstract boolean canExecute(ConqueringPlayer player) throws Exception;

    /**
     * Wil execute the action rendomly
     * @param player the player that will execute the action
     * @throws Exception based on what the Action is about (action with consequences on the board can give an InvalidPositionException)
     */
    //public abstract void executeRandom(ConqueringPlayer player) throws Exception;
}



