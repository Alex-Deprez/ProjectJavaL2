package action;

import gameUtil.player.Player;
import util.Board;
import util.Position;

import java.util.ArrayList;


/**
 * Represent an action in the game
 * The Action will be used by Players to interact in the game in many ways
 */
public abstract class Action {

    private final String name;

    /**
     * Create an Action with a name
     *
     * @param name the name of the Action
     */
    public Action(String name) {
        this.name = name;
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
     * @param board  the board on which we will execute the action
     * @param player the player that will execute the action
     * @return the position where the Action occured
     * @throws Exception based on what the Action is about (action with consequences on the board can give an InvalidPositionException)
     */
    public abstract Position execute(Board board, Player player) throws Exception;

    /**
     * Checks if the player can execute the Action
     * @param board the board on which we will execute the action
     * @param player the player that will execute the action
     * @return true if possible, false otherwise
     * @throws Exception based on what the Action is about (action with consequences on the board can give an InvalidPositionException)
     */
    //public abstract boolean canExecute(Board board, Player player) throws Exception;

}



