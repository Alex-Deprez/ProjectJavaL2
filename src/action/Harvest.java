package action;


import gameUtil.building.Building;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Position;

import java.util.ArrayList;
import java.util.List;

public class Harvest extends Action{

    public Harvest(String name, GameMap map) {
        super(name, map);
    }

    public void execute(ConqueringPlayer player) throws Exception {
        for (Building building : player.getTerritory().keySet()){
            List<Position> posForBuilding = new ArrayList<>(player.getTerritory().get(building));

            for(Position pos : posForBuilding){
                player.addItem(map.getBoard().getCellAt(pos).getBiome().getResource(), map.getBoard().getCellAt(pos).getBuilding().getHarvestRate());
            }

        }

    }

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        return true;
    }
}
