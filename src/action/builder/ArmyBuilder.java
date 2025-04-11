package action.builder;

import gameUtil.building.Army;
import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import action.builder.placementRule.Restriction;
import gameUtil.player.ConqueringPlayer;
import util.Board;


public class ArmyBuilder extends Builder {

    public ArmyBuilder(EntitiesCost<Building> entitiesCost, Restriction restriction) {
        super(entitiesCost,restriction);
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