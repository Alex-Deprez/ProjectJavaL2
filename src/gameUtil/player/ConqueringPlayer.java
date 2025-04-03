package gameUtil.player;

import action.Action;
import util.*;
import gameUtil.item.*;
import java.util.*;
import static java.lang.Math.abs;
import gameUtil.building.*;


/**
 * Represents a player who's capable of conquering territories and managing items.
 * This player has an inventory of items and a territory that contains conquered positions.
 */
public abstract class ConqueringPlayer extends Player {
    
    private Map<Building, List<Position>> territory;
    private Map<Item, Integer> inventory;
    private  Map<String,Integer> controlTerritory;
    private List<Action> actions;
    private boolean HaveHarbord = false;

    /**
     * Constructs a ConqueringPlayer with the specified name.
     * @param name the name of the player
     */
    public ConqueringPlayer(String name) {
        super(name);
        this.territory = new HashMap<>();
        this.inventory = new HashMap<>();
        this.controlTerritory = new HashMap<String,Integer>();
        this.actions = new ArrayList<>();
    }

    /**
     * Returns the territory of the player, organized by building and positions.
     * @return a map of buildings to lists of positions
     */
    public Map<Building, List<Position>> getTerritory() {
        return this.territory;
    }

    public List<Action> getActions(){ return this.actions;}


    public void SetHaveHarbord(boolean HaveHarbord){
        this.HaveHarbord = HaveHarbord;
    }
    public boolean getHaveHarbord(){
        return this.HaveHarbord;
    }
    /**
     * Returns the inventory of items the player owns, mapped to quantities.
     * @return a map of items to their quantities
     */
    public Map<Item, Integer> getInventory() {
        return this.inventory;
    }

    /**
     * Retrun control map of the player
     * @return a map of island to the number of building
     */
    public Map<String,Integer> getControlTerritory(){
        return this.controlTerritory;
    }
    /**
     * Returns the first letter of the player's name, capitalized.
     * @return the capitalized first letter of the player's name
     */
    public String firstLetterName() {
        return ("" + this.getName().charAt(0)).toUpperCase();
    }

    /**
     * Adds a conquered position to the player's territory under a specific building.
     * @param bat the building to associate with the position
     * @param position  the position to be added to the territory
     */
    public void addConqueredPosition(Building bat, Position position) {
        List<Position> builds=this.territory.get(bat);
        if(builds != null ){
            builds.add(position);
        }
        else{
            this.territory.put(bat,new ArrayList<Position>());
            this.territory.get(bat).add(position);
        }

    }

    /**
     * Updates the control of a territory by the player.
     * @param island the island to update the control of
     */
    public void updateControlTerritory(String island){
        if(controlTerritory.containsKey(island)){
            controlTerritory.put(island,controlTerritory.get(island)+1);
        }
        else{
            controlTerritory.put(island,1);
        }
    }

    /**
     * Removes a conquered position from the player's territory under a specific building.
     * @param bat the building to which the position is associated
     * @param position  the position to be removed from the territory
     */
    public void removeConqueredPosition(Building bat, Position position) {
        List<Position> builds=this.territory.get(bat);
        if(builds != null ){
            builds.remove(position);
            if (builds.size() == 0){
                this.territory.remove(bat.generiqueInstance());
            }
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

    public void displayInventory(){
        System.out.println("Inventaire de " + this.getName() + " :");
        for (Map.Entry<Item, Integer> entry : this.getInventory().entrySet()) {
            System.out.println(entry.getKey().getName() + " : " + entry.getValue());
        }
    }

    public void addAction(Action action){
        if (!this.actions.contains(action)){
            this.actions.add(action);
        }
    }

    public void removeAction(Action action){
        if (this.actions.contains(action)){
            this.actions.remove(action);
        }
    }

    public void setAllActions(List<Action> allActions){
        this.actions = allActions;
    }

    public List<Action> actualizeActions() throws Exception {
        List<Action> actionCanDo = new ArrayList<>();
        for(Action action : this.actions){
            if (action.canExecute(this)){
                System.out.println("Ajout de la classe " + action);
                actionCanDo.add(action);
            }
        }
        return actionCanDo;
    }
}
