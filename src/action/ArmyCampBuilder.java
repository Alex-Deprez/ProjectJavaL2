package action;

import gameUtil.building.ArmyCamp;
import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import gameUtil.player.ConqueringPlayer;
import util.Board;


public class ArmyCampBuilder extends Builder{

    public ArmyCampBuilder(EntitiesCost<Building> entitiesCost){
        super(entitiesCost);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return new ArmyCamp(player);
    }
    public boolean canExecute(Board board, ConqueringPlayer player) {
        return getCost().isEnough(player.getInventory()) && hasValidBuildableTile(board);
    }
    public Building referenceEntity() {
        return ArmyCamp.INSTANCE;
    }

}