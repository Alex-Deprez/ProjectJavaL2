package action;

import java.util.List; 
import gameUtil.item.*;
import map.GameMap;

public class ExchangeWithHarbor extends Exchange{
    
    /**
     * Create the Exchange action
     * @param name the name of the action
     * @param board the board on which we
     */
    public ExchangeWithHarbor(String name, GameMap map, List<Resource> resources) {
        super(name, map, resources);
        ExchangeWithHarbor.ressourceneeded = 2;
    }

    
}
