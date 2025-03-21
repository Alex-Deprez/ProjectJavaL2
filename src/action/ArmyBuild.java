package action;
import gameUtil.item.*;
import gameUtil.building.Army;
import gameUtil.building.Building;
import gameUtil.building.Harbor;
import gameUtil.cost.EntitiesCost;
import gameUtil.listchooser.ChooseAmountArmy;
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
public class ArmyBuild extends Build{


    private Buy buyClass;
    /**
	 * Create the Build action
     * @param name the name of the action
     * @param buildings the list of building available
	 */
    public ArmyBuild(String name, Board board, List<Building> buildings, EntitiesCost<Building> buildingCost) {
        super(name, board,buildings,buildingCost);
        this.buyClass = new Buy("Buy",buildingCost);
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
        Building buildingSelected;
        int nbForArmy;
        InteractiveListChooser<Building> chooser = new InteractiveListChooser<Building>();
        ChooseAmountArmy amountChooser = new ChooseAmountArmy();
        do{
            building =  chooser.choose("\"Entrez l'indice du bâtiment que vous voulez placez :\"",super.buildingCost.available(player));
            if (building == null){
                return ;
            }
            buildingSelected = building.newInstanceOf(player);
            position = ChoosePosition.choose(board);
            if(buildingSelected.getName() == Army.INSTANCE.getName()){
                nbForArmy = amountChooser.choose(player);
                player.removeItem(Soldier.INSTANCE,nbForArmy);


            }

        }while(building == Harbor.INSTANCE && !Harbor.seaAround(this.board,position) && this.board.getCellAt(position).fieldIsEmpty());


        this.board.getCellAt(position).setBuilding(buildingSelected);
        System.out.println(player.getName() + " a construit " + board.getCellAt(position).getBuilding().getName() + " en "+ position);
        try{
            this.buildingCost.buyEntity(player,board.getCellAt(position).getBuilding());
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
    public boolean canExecute(ConqueringPlayer p) throws InvalidPositionException {
        if(!buyClass.canExecute(p)){
            System.out.println("Vous ne pouvez acheter aucun batiment");
            return false;

        }
        return true; //plus check si il y a une place libre
    }
}
