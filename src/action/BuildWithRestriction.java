package action;

import gameUtil.building.Building;
import gameUtil.building.Harbor;
import gameUtil.cost.EntitiesCost;

import gameUtil.item.Soldier;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import util.*;

import java.util.ArrayList;
import java.util.List;


/**
 * Represent the BuildHarbor action to build something on a cell
 */ 
public class BuildWithRestriction extends Build{
    /**
	 * Create the BuildHarbor action
     * @param name the name of the action
     * @param buildings the list of building available
	 */
    public BuildWithRestriction(String name, Board board, List<Building> buildings, EntitiesCost<Building> buildingCost) {
        super(name, board,buildings,buildingCost);

    }


    @Override
    public void execute(ConqueringPlayer player) throws InvalidPositionException {
        /*if(player instanceof  AresPlayer){
            execute((AresPlayer) player);
        }
        else{
            super.execute(player);
        }*/
        super.execute(player); //ligne a supprimer et if else à decommenter quand le execute de BuildWithRestriction sera fait,  if et else qui est tres bizarre d'ailleurs
    }
}
