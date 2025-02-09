package map;

import java.util.*;
import gameUtil.biome.*;
import util.*;

// TODO explode into several files
/**
 * The CreateMap class is responsible for generating a game map,
 * including island placement, biome assignment, and map fusion.
 */
public class CreateMap {

    private static final int P_FIELDS = 3;
    private static final Random RANDOM = new Random();
    private static final List<Direction> DIRECTIONS = Arrays.asList(Direction.N, Direction.S, Direction.W, Direction.E);
    private static final List<Biome> BIOMES = Arrays.asList(Forest.INSTANCE, Mountain.INSTANCE, Pasturage.INSTANCE, AgrField.INSTANCE);
    private ArrayList<ArrayList<Position>> islands = new ArrayList<>();

    /**
     * Checks if a position is valid for placing a field.
     * 
     * @param board The game board.
     * @param pos   The position to check.
     * @return True if the position is within bounds and empty, otherwise false.
     * @throws InvalidPositionException If the position is invalid.
     */
    private boolean canPlace(Board board, Position pos) throws InvalidPositionException {
        return board.isInGrid(pos) && board.isEmpty(pos);
    }

    /**
     * Generates a random position within the board dimensions.
     * 
     * -@param xAxis The width of the board.
     * -@param yAxis The height of the board.
     * -@return A randomly generated Position.
     */
    /*private Position getRandomPosition(int xAxis, int yAxis) {
        return new Position(RANDOM.nextInt(xAxis), RANDOM.nextInt(yAxis));
    }*/

    /**
     * Creates a list of all positions on the board.
     * 
     * @param board The game board.
     * @return A list of all board positions.
     */
    private List<Position> makeListPos(Board board) {
        List<Position> pos = new ArrayList<>();
        for (int i = 0; i < board.getYAxis(); i++) {
            for (int y = 0; y < board.getXAxis(); y++) {
                pos.add(new Position(y, i));
            }
        }
        return pos;
    }

    /**
     * Places fields on the board, ensuring valid positioning.
     * 
     * @param board The game board.
     * @throws InvalidPositionException If an invalid position is encountered.
     */
    private void placeFields(Board board) throws InvalidPositionException{
        int nbFieldsToPlace = (board.getXAxis() * board.getYAxis()) / P_FIELDS;
        boolean placed;     
        List<Position> lPos = makeListPos(board);
        int nbEltList = board.getYAxis() * board.getXAxis();    
        Direction direction;
        int nbIsland = 0;
        while(nbFieldsToPlace > 1 && !lPos.isEmpty()){
            islands.add(new ArrayList<Position>());
            Position pos1 = lPos.get(RANDOM.nextInt(nbEltList));
            board.putCellAt(pos1,new Cell());
            nbFieldsToPlace -= 1;
            lPos.remove(pos1);  
            islands.get(nbIsland).add(pos1);        
            Collections.shuffle(DIRECTIONS);
            placed = false;
            ListIterator<Direction> iterator= DIRECTIONS.listIterator();            
            while(iterator.hasNext()&& !placed){
                direction = iterator.next(); 
                nbEltList -= 1;
                Position pos2 = new Position(
                pos1.getX() + direction.getDeltaX(),
                pos1.getY() + direction.getDeltaY()
                );
                if(canPlace(board,pos2)){
                    board.putCellAt(pos2,new Cell());
                    nbFieldsToPlace -= 1;
                    nbEltList -= 1;                 
                    placed = true;
                    lPos.remove(pos2);
                    islands.get(nbIsland).add(pos2);
                }
            }
            nbIsland++;
        }
    }

    /**
     * Checks if two islands should be merged.
     * 
     * @param i1 The first island.
     * @param i2 The second island.
     * @return True if the islands were merged, false otherwise.
     */
    private boolean checkAllPos(ArrayList<Position> i1, ArrayList<Position> i2) {
        for (Position pos : i2) {
            for (Direction dir : DIRECTIONS) {
                Position posNeighbor = new Position(pos.getX() + dir.getDeltaX(), pos.getY() + dir.getDeltaY());
                if (i1.contains(posNeighbor)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Merges nearby islands to ensure connectivity.
     * 
     * @param islands The list of islands on the board.
     */
    private void fusionIsland(ArrayList<ArrayList<Position>> islands) {
        int i = islands.size() - 1;
        int save = 0;
        while(i >0){
            for (int j = i - 1; j >= 0; j--) {
                save = i;
                if (checkAllPos(islands.get(j), islands.get(i))) {
                    islands.get(i).addAll(islands.get(j));
                    islands.remove(islands.get(j));
                    i--;
                }

            }
            i = save;
            i--;

        }
    }

    /**
     * Assigns biomes to board positions.
     * 
     * @param board The game board.
     * @throws InvalidPositionException If an invalid position is encountered.
     */
    private void setBiomes(Board board) throws InvalidPositionException {
        for (int x = 0; x < board.getXAxis(); x++) {
            for (int y = 0; y < board.getYAxis(); y++) {
                Position pos = new Position(x, y);
                if (board.isEmpty(pos)) {
                    board.putCellAt(pos, new Cell(Sea.INSTANCE));
                } else {
                    Biome randomBiome = BIOMES.get(RANDOM.nextInt(BIOMES.size()));
                    board.getCellAt(pos).setBiome(randomBiome);
                }
            }
        }
    }

    /**
     * Returns the list of generated islands.
     * 
     * @return A list of island positions.
     */
    public ArrayList<ArrayList<Position>> getIslands() {
        return islands;
    }

    /**
     * Generates the game map, placing fields, assigning biomes, and merging islands.
     * 
     * @param board The game board.
     * @throws InvalidPositionException If an invalid position is encountered.
     */
    public void generateMap(Board board) throws InvalidPositionException {
        if (board.getXAxis() <= 0 || board.getYAxis() <= 0) {
            throw new IllegalArgumentException("Board dimensions must be positive.");
        }
        placeFields(board);
        setBiomes(board);
        fusionIsland(islands);
    }
}