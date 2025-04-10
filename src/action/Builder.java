package action;

import gameUtil.biome.Sea;
import gameUtil.building.Building;
import gameUtil.cost.*;
import gameUtil.item.Item;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.player.ConqueringPlayer;
import util.*;

public abstract class Builder {

    private final EntitiesCost<Building> entitiesCost;

    public Builder(EntitiesCost<Building> entitiesCost) {
        this.entitiesCost = entitiesCost;
    }

    public abstract Building referenceEntity();

    public Cost getCost() {
        return entitiesCost.getCost(referenceEntity());
    }

    public abstract Building createInstance(ConqueringPlayer player);

    public void execute(ConqueringPlayer player, Board board) throws InvalidPositionException {
        Position position;
        do {
            position = ChoosePosition.choose(board);
        } while (!isValidPosition(board, position));

        Building building = createInstance(player);
        player.addConqueredPosition(building.generiqueInstance(), position);
        board.getCellAt(position).setBuilding(building);
        Cost cost = entitiesCost.getCost(referenceEntity());
        for(Item item : cost.getRequirements().keySet()){
            player.removeItem(item, cost.getRequirements().get(item));
        }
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
