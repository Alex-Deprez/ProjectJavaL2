package action;

import gameUtil.building.Army;
import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import gameUtil.player.ConqueringPlayer;
import util.Board;


public class ArmyBuilder extends Builder{

    public ArmyBuilder(EntitiesCost<Building> entitiesCost){
        super(entitiesCost);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return Army.INSTANCE.newInstanceOf(player);
    }
    public boolean canExecute(Board board, ConqueringPlayer player) {
        return getCost().isEnough(player.getInventory()) && hasValidBuildableTile(board);
    }
    public Building referenceEntity() {
        return Army.INSTANCE;
    }

}