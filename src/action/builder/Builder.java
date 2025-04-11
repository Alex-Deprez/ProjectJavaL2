package action.builder;

import gameUtil.biome.Sea;
import gameUtil.building.Building;
import gameUtil.cost.*;
import gameUtil.item.Item;
import action.builder.placementRule.Restriction;
import gameUtil.listchooser.ChoosePosition;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.*;

import java.util.Map;

import static java.lang.System.exit;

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

    public void execute(ConqueringPlayer player, GameMap map) {
        Position position;
        boolean isAllowed;
        do {
            position = ChoosePosition.choose(map.getBoard());
            isAllowed = this.restriction.isPlacementAllowed(map.getBoard(), position, player);
            if(!isAllowed){
                System.out.println("Le placement n’est pas autorisé. Vérifiez que vous avez saisi les bonnes coordonnées ou que la position respecte les règles.");
            }
        } while (!isValidPosition(map.getBoard(), position) || !isAllowed);
        Building building = createInstance(player);
        try {
            map.getBoard().getCellAt(position).setBuilding(building);
        }
        catch (Exception e) {
            System.out.println("Problème majeur normalement impossible fin de partie obligatoire ici");
            exit(1);
        }
        Cost cost = entitiesCost.getCost(referenceEntity());
        for(Item item : cost.getRequirements().keySet()){
            player.removeItem(item, cost.getRequirements().get(item));
        }
        updatePlayer(map,position,player);
        System.out.println(player.getName() + " a construit " + building.getName() + " en " + position);

    }
    public void updatePlayer(GameMap map, Position position, ConqueringPlayer player)  {
        try{
            player.conquer(map.getBoard().getCellAt(position).getBuilding().generiqueInstance(),position,map.getIslandName(position));
        }
        catch(InvalidPositionException e){
            System.out.println("Invalid position, problème majeur fin de partie");
            exit(1);
        }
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
