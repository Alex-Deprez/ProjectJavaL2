package action;

import gameUtil.building.Building;
import gameUtil.building.Farm;
import gameUtil.cost.EntitiesCost;
import gameUtil.player.ConqueringPlayer;



public class FarmBuilder extends Builder{

    public FarmBuilder(EntitiesCost<Building>entitiesCost){
        super(entitiesCost);
    }

    @Override
    public Building createInstance(ConqueringPlayer player) {
        return new Farm(player);
    }
    public Building referenceEntity() {
        return Farm.INSTANCE; // utilisé juste comme clé dans EntitiesCost
    }

}
