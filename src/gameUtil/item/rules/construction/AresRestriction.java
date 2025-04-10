package gameUtil.item.rules.construction;

import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Board;
import util.InvalidPositionException;
import util.Position;

import static java.lang.System.exit;

public class AresRestriction implements Restriction {
    private final GameMap islandDetector;

    public AresRestriction(GameMap islandDetector) {
        this.islandDetector = islandDetector;
    }
    @Override
    public boolean isPlacementAllowed(Board board, Position position, ConqueringPlayer player) throws InvalidPositionException{
        System.out.println(islandDetector.getIslands());
        String targetIsland = islandDetector.getIslandName(position);
        if (targetIsland == null) {
            return false;
        }
        if (player.getControlTerritory().containsKey(targetIsland)) {
            return board.getCellAt(position).fieldIsEmpty();
        }
        for (var entry : player.getTerritory().entrySet()) {
            if (entry.getKey() instanceof gameUtil.building.Harbor) {
                for (Position p : entry.getValue()) {
                    String island = islandDetector.getIslandName(p);
                    if (targetIsland.equals(island)) {
                        return board.getCellAt(position).fieldIsEmpty();
                    }
                }
            }
        }
        return false;
    }

    public void consequence(Board board, Position position, ConqueringPlayer player)  {
        player.updateControlTerritory(this.islandDetector.getIslandName(position));
        try{
            player.addConqueredPosition(board.getCellAt(position).getBuilding().generiqueInstance(),position);
        }
        catch(InvalidPositionException e){
            System.out.println("Invalid position, problème majeur fin de partie");
            exit(1);
        }
    }
}
