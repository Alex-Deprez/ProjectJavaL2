package action;

import gameUtil.building.Building;
import gameUtil.building.Harbor;
import gameUtil.cost.EntitiesCost;

import gameUtil.listchooser.ChoosePosition;
import gameUtil.listchooser.InteractiveListChooser;

import gameUtil.player.ConqueringPlayer;
import map.IslandDetector;
import util.*;

import java.util.ArrayList;
import java.util.List;



/**
 * Represent the BuildHarbor action to build something on a cell
 */ 
public class BuildWithRestriction extends Action{

    private final IslandDetector islandDetector ;
    protected final List<Building> buildings;
    protected final EntitiesCost<Building> buildingCost;
    /**
	 * Create the BuildHarbor action
     * @param name the name of the action
     * @param buildings the list of building available
	 */
    public BuildWithRestriction(String name, Board board, List<Building> buildings, EntitiesCost<Building> buildingCost) {
        super(name, board);
        this.buildings = buildings;
        this.buildingCost = buildingCost;
        this.islandDetector =  new IslandDetector(board);


    }




    /**
     * Will build a building on a given position by a player

     * @param player the player that will execute the action
     * @return the position where the Build action occured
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
            building =  chooser.choose("\"Entrez l'indice du bâtiment que vous voulez placez :\"",buildingCBB);
            if (building == null){
                return ;
            }
            ChoosePosition choosePosition = new ChoosePosition();
            position = choosePosition.choose(board);

        }while(!this.canPlace(position,player) ||  building == Harbor.INSTANCE && !BuildHarbor.INSTANCE.canPlaceAt(this.board, position));


       try{
            this.buildingCost.buyEntity(player,building);
            building = building.newInstanceOf(player);
            this.board.getCellAt(position).setBuilding(building);
            player.addConqueredPosition(building.generiqueInstance(), position);
            player.updateControlTerritory(this.islandDetector.getIslandName(position));
            System.out.println(player.getName() + " a construit " + board.getCellAt(position).getBuilding().getName() + " en "+ position);
        } catch (NonExistentEntityException e) {
            throw new RuntimeException(e);
        } catch(NotEnougthItem e){
            throw new RuntimeException(e);
        }

    }

    /**
     * Can place to the given position 
     * @param pos given position
     * @return true if can place else false
     */
    public boolean canPlace(Position pos,ConqueringPlayer player) throws InvalidPositionException{
        if( player.getControlTerritory().containsKey(this.islandDetector.getIslandName(pos))){
            return this.board.getCellAt(pos).fieldIsEmpty() ;
        }
        if( player.getHaveHarbord()){
            for (int value : player.getControlTerritory().values()){
                if(value < 2){
                    return false;
                }
            }
            return this.board.getCellAt(pos).fieldIsEmpty();
        }
        return false;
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
        boolean res = buildingCost.available(player);
        if(!res){
            return false;
        }
        int i=0;
        // Map de player.getControlTerritory si il y a assez de batiment par ile .
        boolean condition = true;
        while (condition && i < this.board.getXAxis()) {
            int j = 0;
            while (condition && j < this.board.getYAxis()) {
                condition = !canPlace(new Position(i,j),player);
                j++;
            }
            i++;
        }
        return !condition && res;
        //plus check si il y a une place libre
    }

    public List<Building> buildingCanBeBuild(ConqueringPlayer player){
       List<Building> res = new ArrayList<>();
        this.buildingCost.getTableCost().forEach( (entity, cost) -> {
            if(cost.isEnough(player.getInventory())) {
                res.add(entity);
            }

        } );
        return res;
    }

}
