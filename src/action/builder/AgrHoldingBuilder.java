package action.builder;

import gameUtil.building.AgrHolding;
import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import action.builder.placementRule.Restriction;
import gameUtil.player.ConqueringPlayer;
import util.Board;


public class AgrHoldingBuilder extends Builder {

    public AgrHoldingBuilder(EntitiesCost<Building>entitiesCost, Restriction restriction) {
        super(entitiesCost,restriction);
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