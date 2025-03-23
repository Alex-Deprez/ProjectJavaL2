package action;
import gameUtil.cost.*;
import gameUtil.listchooser.*;
import gameUtil.building.*;
import gameUtil.player.ConqueringPlayer;
import util.*;


import java.util.List;



/**
 * Represent the BuildHarbor action to build something on a cell
 */
public class Build extends Action{

    protected final List<Building> buildings;
    protected final EntitiesCost<Building> buildingCost;


    /**
	 * Create the BuildHarbor action
     * @param name the name of the action
     * @param buildings the list of building available
	 */
    public Build(String name, Board board, List<Building> buildings, EntitiesCost<Building> buildingCost) {
        super(name, board);
        this.buildings = buildings;
        this.buildingCost = buildingCost;

    }



    /**
     * Will build a building on a given position by a player

     * @param player the player that will execute the action
     * @return the position where the BuildHarbor action occured
     * @throws InvalidPositionException the position given is out of bound
     */

    public void execute(ConqueringPlayer player)  throws InvalidPositionException {
        Building building;
        Position position;
        InteractiveListChooser<Building> chooser = new InteractiveListChooser<Building>();
        List<Building> buildingCBB =  buildingCanBeBuild(player);
        if (buildingCBB.contains(Harbor.INSTANCE)) {
            if(!BuildHarbor.INSTANCE.canBePlaced(this.board)){
                System.out.println("debug");
                buildingCBB.remove(Harbor.INSTANCE);
            }
        }
        do{
            building = chooser.choose("\"Entrez l'indice du bâtiment que vous voulez placez :\"", buildingCBB);
            if (building == null){
                return ;
            }

            position = ChoosePosition.choose(board);

        }while(building == Harbor.INSTANCE && !BuildHarbor.INSTANCE.canPlaceAt(this.board, position));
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
    public void addBuilding(Building building, Cost cost){
        this.buildings.add(building);
        this.buildingCost.addCost(building, cost);
    }

    /**
	 * 
	 */
    public boolean canExecute(ConqueringPlayer p){
        int i = 0;
        int j = 0;
        boolean condition = true;
        for(Cell[] row: this.board.getGrid()) {
            for (Cell cell : row) {
                if (cell.fieldIsEmpty()) {
                    condition = false;
                }
                j++;
            }
        }

        return !buildingCanBeBuild(p).isEmpty() && !condition;
    }
    public List<Building> buildingCanBeBuild(ConqueringPlayer player){

        return this.buildingCost.available(player);
    }
}
