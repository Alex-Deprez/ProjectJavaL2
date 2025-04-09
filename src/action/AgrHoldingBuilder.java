package action;

import gameUtil.building.AgrHolding;
import gameUtil.building.Building;
import gameUtil.cost.EntitiesCost;
import gameUtil.player.ConqueringPlayer;



public abstract class AgrHoldingBuilder extends Builder{

    public AgrHoldingBuilder(EntitiesCost<Building>entitiesCost){
        super(entitiesCost);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return new AgrHolding(player);
    }
    public Building referenceEntity() {
        return AgrHolding.INSTANCE;
    }

}