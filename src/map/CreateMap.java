package map;

import java.util.*;
import gameUtil.biome.*;
import util.*;

// TODO explode into several files
/**
 * The CreateMap class is responsible for generating a game map,
 * including island placement, biome assignment, and map fusion.
 */
public  class CreateMap {

    private static final int P_FIELDS = 3;
    private static final Random RANDOM = new Random();
    private static final List<Direction> DIRECTIONS = Arrays.asList(Direction.N, Direction.S, Direction.W, Direction.E);
    private static final List<Biome> BIOMES = Arrays.asList(Forest.INSTANCE, Mountain.INSTANCE, Pasturage.INSTANCE, AgrField.INSTANCE);


    /**
     * Checks if a position is valid for placing a field.
     * 
     * @param board The game board.
     * @param pos   The position to check.
     * @return True if the position is within bounds and empty, otherwise false.
     * @throws InvalidPositionException If the position is invalid.
     */
    private static boolean canPlace(Board board, Position pos) throws InvalidPositionException {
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
    private static List<Position> makeListPos(Board board) {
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
    private static void placeFields(Board board) throws InvalidPositionException{
        int nbFieldsToPlace = (board.getXAxis() * board.getYAxis()) / P_FIELDS;
        boolean placed;     
        List<Position> lPos = makeListPos(board);
        int nbEltList = board.getYAxis() * board.getXAxis();    
        Direction direction;
        
        while(nbFieldsToPlace > 1 && !lPos.isEmpty()){
            
            Position pos1 = lPos.get(RANDOM.nextInt(nbEltList));
            board.putCellAt(pos1,new Cell());
            nbFieldsToPlace -= 1;
            lPos.remove(pos1);  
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
                   
                }
            }
        }
    }

   

    /**
     * Assigns biomes to board positions.
     * 
     * @param board The game board.
     * @throws InvalidPositionException If an invalid position is encountered.
     */
    private static void setBiomes(Board board) throws InvalidPositionException {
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
     * Generates the game map, placing fields, assigning biomes, and merging islands.
     * 
     * @param board The game board.
     * @throws InvalidPositionException If an invalid position is encountered.
     */
    public static void generateMap(Board board) throws InvalidPositionException {
        if (board.getXAxis() <= 0 || board.getYAxis() <= 0) {
            throw new IllegalArgumentException("Board dimensions must be positive.");
        }
        placeFields(board);
        setBiomes(board);
       
    }
}