package action.builder;

import gameUtil.building.Building;
import gameUtil.building.Farm;
import gameUtil.cost.EntitiesCost;
import action.builder.placementRule.Restriction;
import gameUtil.player.ConqueringPlayer;
import util.Board;


public class FarmBuilder extends Builder {

    public FarmBuilder(EntitiesCost<Building>entitiesCost, Restriction restriction) {
        super(entitiesCost,restriction);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return new Farm(player);
    }
    public boolean canExecute(Board board, ConqueringPlayer player) {
        return getCost().isEnough(player.getInventory()) && hasValidBuildableTile(board);
    }
    public Building referenceEntity() {
        return Farm.INSTANCE; // utilisé juste comme clé dans EntitiesCost
    }

}
