package map;


import java.util.List;
import java.util.Map;
import java.util.Queue;

import gameUtil.biome.Sea;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

import util.*;


/**
 * Represents an island detector that can detect islands on a map.
 */
public class GameMap {
    private Map<String,List<Position>> islands;
    private final Board board;


    /**
     * Will construct the map and make the list of the islands
     * @param x number of columns in our game
     * @param y number of lines in our game
     */
    public GameMap(int x , int y ) {
        
        this.board = new Board(x,y);
        try{
            CreateMap.generateMap(board);
            this.islands = new HashMap<>();
            this.detectIslands();
        }catch(Exception e){
            System.out.println(e);
        }


    }

    /**
     * Returns the board of the detector.
     * @return the board of the detector
     */
    public Board getBoard() {
        return this.board;
    }
    
    /**
     * Returns the islands detected by the detector.
     * @return a map of island names to lists of positions
     */
    public Map<String,List<Position>> getIslands() {
        return this.islands;
    }

    
    /**
     * Detects the islands on the board.
    */
    private void detectIslands() throws InvalidPositionException{
        int nb = 1 ;
        for (int i = 0; i < this.board.getXAxis(); i++){
            for (int j = 0; j < this.board.getYAxis(); j++){
                Position pos = new Position(i,j);
                Cell cell = this.board.getCellAt(pos);
                if(cell.getBiome() != Sea.INSTANCE && this.getIslandName(pos) == null){
                    List<Position> island = getIsland(pos);
                    if(island.size() > 1){
                        this.islands.put("Island" + nb, island);
                        nb++;
                    }
                }
            }
        }       
    }

    /**
     * returns the list of position who composed an Island 
     * @param pos the position to check
     * @return the list of position who composed an Island
     */
    private List<Position> getIsland(Position pos) throws InvalidPositionException{
        Queue<Position> queue = new LinkedList<>();
        ArrayList<Position> island = new ArrayList<>();
        Position current ;
        queue.add(pos);
        while(!queue.isEmpty()){
            current = queue.poll();
            if(!island.contains(current)){
                island.add(current);
            }
            for (Position next : this.board.getNeighbours(current)){
                Cell cell = this.board.getCellAt(next);
                if(!island.contains(next) && cell.getBiome() != Sea.INSTANCE){
                    queue.add(next);
                }
            }
            
        }
        
        return island;
    }



    /**
     * Returns the name of the island that contains the specified position.
     * @param pos the position to check
     * @return the name of the island that contains the position
     */
    public String getIslandName(Position pos) {
        for (Map.Entry<String, List<Position>> entry : this.islands.entrySet()) {
            if (entry.getValue().contains(pos)) {
                return entry.getKey();
            }
        }
        return null;
    }
}
