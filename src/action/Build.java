package action;
import gameUtil.cost.*;
import gameUtil.listchooser.*;
import gameUtil.building.*;
import gameUtil.player.AresPlayer;
import gameUtil.player.ConqueringPlayer;
import util.*;

import java.util.ArrayList;
import java.util.List;



/**
 * Represent the BuildHarbor action to build something on a cell
 */
public class Build extends Action{

    /**
     * List of available buildings that can be constructed.
     */
    protected final List<Building> buildings;

    /**
     * The cost associated with each building.
     */
    protected final EntitiesCost<Building> buildingCost;


    /**
     * Creates a Build action.
     *
     * @param name         the name of the action
     * @param board        the game board
     * @param buildings    the list of buildings available for construction
     * @param buildingCost the cost associated with constructing each building
     */
    public Build(String name, Board board, List<Building> buildings, EntitiesCost<Building> buildingCost) {
        super(name, board);
        this.buildings = buildings;
        this.buildingCost = buildingCost;

    }



    /**
     * Executes the build action by placing a building at a specified position.
     *
     * @param player the player executing the action
     * @throws InvalidPositionException if the specified position is out of bounds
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

            ChoosePosition chooserInstance = new ChoosePosition();
            position = chooserInstance.choose(board);

        }while(building == Harbor.INSTANCE && !BuildHarbor.INSTANCE.canPlaceAt(this.board, position));
        try{
            player.addConqueredPosition(building.generiqueInstance(),position);
            this.buildingCost.buyEntity(player,building);
            building = building.newInstanceOf(player);
            this.board.getCellAt(position).setBuilding(building);
            System.out.println(player.getName() + " a construit " + board.getCellAt(position).getBuilding().getName() + " en "+ position);
            
        } catch (NonExistentEntityException e) {
            throw new RuntimeException(e);
        }catch(NotEnougthItem e){
            throw new RuntimeException(e);
        }

    }

    /**
     * Adds a building to the list of available buildings with its associated cost.
     *
     * @param building the building to add
     * @param cost     the cost associated with the building
     */
    public void addBuilding(Building building, Cost cost) {
        this.buildings.add(building);
        this.buildingCost.addCost(building, cost);
    }

    /**
     * Checks if the build action can be executed.
     *
     * @param player the player attempting to execute the action
     * @return true if the player can execute the action, false otherwise
     */
    public boolean canExecute(ConqueringPlayer player) {
        boolean condition = true;
        for (Cell[] row : this.board.getGrid()) {
            for (Cell cell : row) {
                if (cell.fieldIsEmpty()) {
                    condition = false;
                }
            }
        }
        return !buildingCanBeBuild(player).isEmpty() && !condition;
    }

    /**
     * Retrieves the list of buildings that the player can construct.
     *
     * @param player the player attempting to build
     * @return a list of buildings the player can construct
     */
    public List<Building> buildingCanBeBuild(ConqueringPlayer player) {
       List<Building> res = new ArrayList<>();
        this.buildingCost.getTableCost().forEach( (entity, cost) -> {
            if(cost.isEnough(player.getInventory())) {
                res.add(entity);
            }

        } );
        return res;
    }
}
