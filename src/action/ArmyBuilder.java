package action;

import gameUtil.building.Army;
import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import gameUtil.player.ConqueringPlayer;



public abstract class ArmyBuilder extends Builder{

    public ArmyBuilder(EntitiesCost<Building> entitiesCost){
        super(entitiesCost);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return new Army(player);
    }
    public Building referenceEntity() {
        return Army.INSTANCE;
    }

}