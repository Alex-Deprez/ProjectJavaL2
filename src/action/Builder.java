package action;

import gameUtil.biome.Sea;
import gameUtil.building.Building;
import gameUtil.cost.*;
import gameUtil.item.Item;
import gameUtil.item.rules.construction.Restriction;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.player.ConqueringPlayer;
import util.*;

public abstract class Builder {

    private final EntitiesCost<Building> entitiesCost;
    private final Restriction restriction;

    public Builder(EntitiesCost<Building> entitiesCost, Restriction restriction) {
        this.entitiesCost = entitiesCost;
        this.restriction = restriction;
    }

    public abstract Building referenceEntity();

    public Cost getCost() {
        return entitiesCost.getCost(referenceEntity());
    }

    public abstract Building createInstance(ConqueringPlayer player);

    public void execute(ConqueringPlayer player, Board board) throws Exception {
        Position position;
        boolean isAllowed = false;
        do {
            position = ChoosePosition.choose(board);
            isAllowed = this.restriction.isPlacementAllowed(board, position, player);
            System.out.println("Est-ce que le placement est autorisé ? " + isAllowed);
        } while (!isValidPosition(board, position) || !isAllowed);
        Building building = createInstance(player);
        player.addConqueredPosition(building.generiqueInstance(), position);
        board.getCellAt(position).setBuilding(building);
        Cost cost = entitiesCost.getCost(referenceEntity());
        for(Item item : cost.getRequirements().keySet()){
            player.removeItem(item, cost.getRequirements().get(item));
        }
        this.restriction.consequence(board,position,player);
        System.out.println(player.getName() + " a construit " + building.getName() + " en " + position);

    }

    public abstract boolean canExecute(Board board, ConqueringPlayer player);

    public boolean isValidPosition(Board board, Position position) {
        try{
        Cell cell = board.getCellAt(position);
        return cell.fieldIsEmpty() && !(cell.getBiome() instanceof Sea);}
        catch(Exception e){
            return false;
        }
    }

    public boolean hasValidBuildableTile(Board board) {
        for (Cell[] row : board.getGrid()) {
            for (Cell cell : row) {
                if (cell.fieldIsEmpty() && !(cell.getBiome() instanceof Sea)) {
                    return true;
                }
            }
        }
        return false;
    }
    public String toString(){
        return referenceEntity().toString();
    }
}
