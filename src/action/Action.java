package action;


import gameUtil.player.ConqueringPlayer;
import map.GameMap;


/**
 * Represent an action in the game
 * The Action will be used by Players to interact in the game in many ways
 */
public abstract class Action {

    private final String name;
    protected GameMap map;

    /**
     * Create an Action with a name
     *
     * @param name the name of the Action
     */
    public Action(String name, GameMap map) {
        this.name = name;
        this.map = map;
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
     * Will execute the action randomly
     * @param player the player that will execute the action
     * @throws Exception based on what the Action is about (action with consequences on the board can give an InvalidPositionException)
     */
    //public abstract void executeRandom(ConqueringPlayer player) throws Exception;

    public String toString() {
        return this.getName();
    }
    
    @Override
    public boolean equals(Object obj) {
        if ((obj == null) || !(obj instanceof Action) || (!obj.getClass().getName().equals(this.getClass().getName())) )
        	return false;
        Action other = (Action) obj;
        return this.getName().equals(other.getName());
    }
}