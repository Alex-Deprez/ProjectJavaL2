package gameUtil.objective;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;

public interface Objective {
    boolean isCompleted(ConqueringPlayer player,GameMap map) ;

}
