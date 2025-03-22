package action;

import gameUtil.building.Building;
import gameUtil.building.Harbor;
import gameUtil.cost.EntitiesCost;

import gameUtil.item.Soldier;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.InvalidPositionException;
import util.NonExistentEntityException;
import util.Position;

import java.util.List;


/**
 * Represent the Build action to build something on a cell
 */ 
public class BuildWithRestriction extends Build{
    /**
	 * Create the Build action
     * @param name the name of the action
     * @param buildings the list of building available
	 */
    public BuildWithRestriction(String name, Board board, List<Building> buildings, EntitiesCost<Building> buildingCost) {
        super(name, board,buildings,buildingCost);

    }


    @Override
    public void execute(ConqueringPlayer player) throws InvalidPositionException {
        if(player instanceof  AresPlayer){
            execute((AresPlayer) player);
        }
        else{
            super.execute(player);
        }

    }

    /**
     * Will build a building on a given position by a player

     * @param player the player that will execute the action
     * @return the position where the Build action occured
     * @throws InvalidPositionException the position given is out of bound
     */

    public void execute(AresPlayer player)  throws InvalidPositionException {
        Building building;
        Position position;
        InteractiveListChooser<Building> chooser = new InteractiveListChooser<Building>();

        do{
            building =  chooser.choose("\"Entrez l'indice du bâtiment que vous voulez placez :\"",super.buildingCost.available(player));
            if (building == null){
                return ;
            }
            position = ChoosePosition.choose(board);
        }while(building == Harbor.INSTANCE && !Harbor.seaAround(this.board,position) && this.board.getCellAt(position).fieldIsEmpty());


       try{
           player.addConqueredPosition(building.generiqueInstance(),position);
           this.buildingCost.buyEntity(player,building);
            building = building.newInstanceOf(player);
            this.board.getCellAt(position).setBuilding(building);
            System.out.println(player.getName() + " a construit " + board.getCellAt(position).getBuilding().getName() + " en "+ position);
        } catch (NonExistentEntityException e) {
            throw new RuntimeException(e);
        }

    }

    /**
	 * 
	 */
    public void addBuilding(Building building) {
        this.buildings.add(building);
    }
    /**
	 * 
	 */
    public boolean canExecute(ConqueringPlayer player) throws InvalidPositionException {


        return true;
        //plus check si il y a une place libre
    }
}
