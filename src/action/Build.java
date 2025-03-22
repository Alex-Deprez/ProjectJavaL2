package action;
import gameUtil.cost.*;
import gameUtil.listchooser.*;
import gameUtil.building.*;
import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.InvalidPositionException;
import util.NonExistentEntityException;
import util.Position;




import java.util.List;



/**
 * Represent the Build action to build something on a cell
 */
public class Build extends Action{

    protected final List<Building> buildings;
    protected final EntitiesCost<Building> buildingCost;


    /**
	 * Create the Build action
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
     * @return the position where the Build action occured
     * @throws InvalidPositionException the position given is out of bound
     */

    public void execute(ConqueringPlayer player)  throws InvalidPositionException {
        Building building;
        Position position;
        InteractiveListChooser<Building> chooser = new InteractiveListChooser<Building>();
        do{
            building = chooser.choose("\"Entrez l'indice du bâtiment que vous voulez placez :\"",this.buildingCost.available(player));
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
    public void addBuilding(Building building, Cost cost){
        this.buildings.add(building);
        this.buildingCost.addCost(building, cost);
    }

    /**
	 * 
	 */
    public boolean canExecute(ConqueringPlayer p) throws InvalidPositionException {
        int i = 0;
        int j = 0;
        boolean condition = true;
        while (condition) {
            while (condition) {
                if(this.board.getCellAt(new Position(i, j)).fieldIsEmpty()){
                    condition = false;
                }
                j++;
            }
            i++; //Provoquera 100% une boucle infinie si il y a aucune position valide
        }

        return buildingCost.available(p).size() > 0 && !condition;
    }
}
