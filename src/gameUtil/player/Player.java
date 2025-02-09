package gameUtil.player;


/**
 * Represents a player in the game.
 * A player has a name and can perform various actions in the game.
 */
public abstract class Player {
    
    private String name;

    /**
     * Constructs a player with the specified name.
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the player.
     * @return the player's name
     */
    public String getName() {
        return this.name;
    }
}