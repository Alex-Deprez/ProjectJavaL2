package gameUtil.player;

import action.Action;
import util.*;
import gameUtil.item.*;
import gameUtil.objective.Objective;
import map.GameMap;

import java.util.*;
import static java.lang.Math.abs;
import gameUtil.building.*;


/**
 * Represents a player who's capable of conquering territories and managing items.
 * This player has an inventory of items and a territory that contains conquered positions.
 */
public abstract class ConqueringPlayer {
	
	
	private final String name;
    private final Map<Building, List<Position>> territory;
    private final Map<Item, Integer> inventory;
    private final Map<String,Integer> conqueredIsland;
    protected List<Action> actions;
    private int ressourceNeededForExchange;
    protected Objective objective;
    private  String color;

    /**
     * Constructs a ConqueringPlayer with the specified name.
     * @param name the name of the player
     */
    public ConqueringPlayer(String name) {
        this.name = name;
        this.territory = new HashMap<>();
        this.conqueredIsland = new HashMap<>();
        this.inventory = new HashMap<>();
        this.actions = new ArrayList<>();
        this.ressourceNeededForExchange = 3;
        this.objective = null;
    }
    
    /**
     * Returns the name of the player.
     * @return the player's name
     */
    public String getName() {
        return this.name ;
    }
    public String getColor(){
        return this.color;
    }

    public void setColor(String color){
        this.color = color;
    }
    /**
     * Returns the territory of the player, organized by building and positions.
     * @return a map of buildings to lists of positions
     */
    public Map<Building, List<Position>> getTerritory() {
        return this.territory;
    }

    /**
     * Retrieves the list of actions available to the player.
     *
     * @return a list of {@link Action} objects representing the player's actions.
     */
    public List<Action> getActions(){ 
        return this.actions;
    }

    /**
     * Retrieves the objective of the player.
     *
     * @return the player's objective, or null if not set.
     */
    public Objective getObjective() {
        return this.objective;
    }

    /**
     * Sets the objective for the player.
     *
     * @param objective the objective to be assigned to the player.
     */
    public void setObjective(Objective objective) {
        this.objective = objective;
    }

    /**
     * check if the player is the winner
     * @param map the game map
     * @return true if the player is the winner, false otherwise
     */
    public boolean isWinner(GameMap map){
        if(this.objective != null){
            return this.objective.isCompleted(this, map);
        }
        return false;
    }

    /**
     * Retrieves the number of instances of a specific type of building in the player's territory.
     *
     * @param b The building type to count. This should be a generic instance of the building type.
     * @return The number of instances of the specified building type in the player's territory.
     *         Returns 0 if the building type is not present in the territory.
     */
    public int getNumberOf(Building b){
        Building building = b.generiqueInstance();
        if(territory.containsKey(building)){
            return territory.get(building).size();
        }
        return 0;
    }

    /**
     * Checks if the player has at least one instance of a specific type of building in their territory.
     *
     * @param building The building type to check. This should be a generic instance of the building type.
     * @return true if the player has at least one instance of the specified building type, false otherwise.
     */
    public boolean haveBuilding(Building building){
        return getNumberOf(building) > 0;
    }

    /**
     * Checks if the player has conquered a specific island.
     * @param island the name of the island to check
     * @return true if the player has conquered the island, false otherwise
     */
    public boolean hasBuiltOnIsland(String island){
        return this.conqueredIsland.containsKey(island);
    }

    /**
     * Returns the inventory of items the player owns, mapped to quantities.
     * @return a map of items to their quantities
     */
    public Map<Item, Integer> getInventory() {
        return this.inventory;
    }

    /**
     * Return control map of the player
     * @return a map of island to the number of building
     */
    public Map<String,Integer> getConqueredIsland(){
        return this.conqueredIsland;}

    /**
     * Returns the first letter of the player's name, capitalized.
     * @return the capitalized first letter of the player's name
     */
    public String firstLetterName() {
        return ("" + this.getName().charAt(0)).toUpperCase();
    }
    /**
     * Checks if the player has more than two buildings on each conquered island.
     * @return true if the player has more than two buildings on each island, false otherwise
     */
    public boolean haveMoreThanTwoBuildingsOnEachIsland(){
        for(int i : conqueredIsland.values()){
            if(i<2){
                return false;
            }
        }
        return true;
    }   

    /**
     * Adds a conquered position to the player's territory under a specific building.
     * @param b the building to associate with the position
     * @param b the building to associate with the position
     * @param position  the position to be added to the territory
     */
    private void addConqueredPosition(Building b, Position position) {
        Building building = b.generiqueInstance();
        List<Position> builds = this.territory.get(building);
        if(builds != null && !builds.contains(position)){
            builds.add(position);
        }
        else{
            List<Position> newList = new ArrayList<>();
            newList.add(position);
            this.territory.put(building, newList);
        }
    }

    /**
     * Conquers a building at a specified position and updates the conquered island count.
     *
     * @param b        The building to be conquered.
     * @param position The position of the building to be conquered.
     * @param island   The name of the island where the building is located. If null, no island count is updated.
     */
    public void conquer(Building b, Position position,String island) {
        addConqueredPosition(b, position);
        if (island != null) {
            conqueredIsland.compute(island, (e, current) -> current == null ? 1 : current + 1);
        }
    }

    /**
     * Destroys a building at a specified position and updates the conquered island data.
     *
     * @param b        The building to be destroyed.
     * @param position The position of the building to be destroyed.
     * @param island   The name of the island where the building is located. If null, no island data is updated.
     */
    public void destroy(Building b, Position position,String island) {
        removeConqueredPosition(b, position);
        if (island != null) {
            conqueredIsland.compute(island, (e, current) -> current == null ? 0 : current - 1);
        }
    }

    /**
     * Removes a conquered position from the player's territory under a specific building.
     * @param bat the building to which the position is associated
     * @param position  the position to be removed from the territory
     */
    private void removeConqueredPosition(Building bat, Position position) {
        List<Position> builds = this.territory.get(bat.generiqueInstance());
        if(builds != null){
            builds.remove(position);
            }
        }


    /**
     * Upgrades a conquered position from one building to another.
     * @param b1        the current building of the position
     * @param b2        the new building to upgrade to
     * @param position  the position to upgrade
     */
    public void upgradeConqueredPosition(Building b1, Building b2, Position position) {
        this.removeConqueredPosition(b1, position);
        this.addConqueredPosition(b2, position);
    }

    /**
     * Adds a specified amount of a item to the player's inventory.
     * @param item      the item to add
     * @param number    the number of the item to add
     */
    public void addItem(Item item, Integer number) {
        this.updateItem(item, abs(number));
    }

    /**
     * Removes a specified amount of a item from the player's inventory.
     * @param item      the item to remove
     * @param number    the number of the item to remove
     */
    public void removeItem(Item item, Integer number) {
        this.updateItem(item, -abs(number));

    }


    /**
     * Updates the amount of a item in the player's inventory.
     * @param item      the item to update
     * @param number    the change in the number of the item (positive or negative)
     */
    private void updateItem(Item item, Integer number) {
        Map<Item, Integer> inv = this.getInventory();
        if (inv.containsKey(item)) {
            int currentNb = inv.get(item);
            inv.replace(item, currentNb + (number));
        }
        else{
            inv.put(item,number);
        }
    }

    /**
     * Displays the inventory of the player in the console.
     * The inventory includes the name of each item and its corresponding quantity.
     * The output format is:
     * "Inventaire de [PlayerName] :"
     * followed by a list of items and their quantities.
     */
    public void displayInventory(){
        System.out.println("Inventaire de " + this.getName() + " :");
        for (Map.Entry<Item, Integer> entry : this.getInventory().entrySet()) {
            System.out.println(entry.getKey().getName() + " : " + entry.getValue());
        }
    }

    /**
     * Adds an action to the player's list of actions if it is not already present.
     *
     * @param action the action to be added
     */
    public void addAction(Action action){
        if (!this.actions.contains(action)){
            this.actions.add(action);
        }
    }

    /**
     * Removes the specified action from the player's list of actions.
     *
     * @param action the action to be removed from the player's actions
     */
    public void removeAction(Action action){
        this.actions.remove(action);
    }

    /**
     * Sets the list of actions for the player.
     *
     * @param allActions the list of actions to be assigned to the player
     */
    public void setAllActions(List<Action> allActions){
        this.actions = allActions;
    }

    public List<Action> actualizeActions() throws Exception {
        List<Action> actionCanDo = new ArrayList<>();
        for(Action action : this.actions){
            if (action.canExecute(this)){
                actionCanDo.add(action);
            }
        }
        return actionCanDo;
    }

    public abstract void changeRessourceNeeded();

    public int getRessourceNeededForExchange(){
        return this.ressourceNeededForExchange;
    }


    /**
     * Will check if the number of island is full of buildings of the player
     * @param map
     * @return the number of island full of buildings for a player
     */
    public int nbFullIsland(GameMap map){
        int nbFull = 0;
        int nbPlaceTakenForIsland = 0;
        for(String island : map.getIslands().keySet()) {
            if(this.getConqueredIsland().get(island)!= null) {
                for(Position pos : map.getIslands().get(island)){
                    try {
                        if (map.getBoard().getCellAt(pos).getBuilding() != null) {
                            nbPlaceTakenForIsland += 1;
                        }
                    } catch (InvalidPositionException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
            nbFull += nbPlaceTakenForIsland == map.getIslands().get(island).size() ? 1 : 0 ;
            nbPlaceTakenForIsland = 0;
        }
        return nbFull;
    }

}
