package action;

import gameUtil.building.AgrHolding;
import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import gameUtil.player.ConqueringPlayer;
import util.Board;


public class AgrHoldingBuilder extends Builder{

    public AgrHoldingBuilder(EntitiesCost<Building>entitiesCost){
        super(entitiesCost);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return new AgrHolding(player);
    }
    public boolean canExecute(Board board, ConqueringPlayer player) {
        return getCost().isEnough(player.getInventory()) && hasValidBuildableTile(board);
    }
    public Building referenceEntity() {
        return AgrHolding.INSTANCE;
    }

}