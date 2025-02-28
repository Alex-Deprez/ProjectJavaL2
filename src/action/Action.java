package action;

import gameUtil.player.Player;
import util.Board;
import util.Position;


//JAVADOC
public abstract class Action {

    private final String name;

    // JAVADOC
    public Action(String name) {
        this.name = name;
    }
    
    // JAVADOC
    public String getName() {
        return this.name;
    }
    
    // JAVADOC
    public abstract Position execute(Board board, Player player)throws Exception;

}
