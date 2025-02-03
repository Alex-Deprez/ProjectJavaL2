package map;
import java.util.*;
import gameUtil.biome.*;
import util.*;

/////
public class CreateMap {

	private static final int P_FIELDS = 3;
	//private static final int NB_BIOME = 1;
	private static final Random RANDOM = new Random();
	private static final List<Direction> DIRECTIONS = Arrays.asList(Direction.N,Direction.S,Direction.W,Direction.E);;
	private static final List<Biome> BIOMES = Arrays.asList(Biome.FOREST,Biome.MOUNTAIN,Biome.PASTURAGE,Biome.AGR_FIELD);
	private ArrayList<ArrayList<Position>> islands = new ArrayList<ArrayList<Position>>();
	/////
	private Boolean canPlace(Board board, Position pos) throws InvalidPositionException{	
		return board.isInGrid(pos) && board.isEmpty(pos);
	}

	/////
	private Position getRandomPosition(int xAxis, int yAxis){
		return new Position(RANDOM.nextInt(xAxis),RANDOM.nextInt(yAxis));
	}

	/////
	
	private List<Position> makeListPos(Board board){
		List<Position> pos = new ArrayList<Position>();
		for(int i = 0; i<board.getYAxis(); i++){
			for (int y = 0; y<board.getXAxis(); y++){
				pos.add(new Position(y,i));
			}
		}
		return pos;
	}
	/////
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


	private boolean checkAllPos(ArrayList<Position> i1, ArrayList<Position> i2){
		for (Position pos : i2){
			for(Direction dir : DIRECTIONS){
				Position posNeighbor = new Position(pos.getX() + dir.getDeltaX(),pos.getY() + dir.getDeltaY());
				if (i1.contains(posNeighbor)){
					i1.addAll(i2);
					islands.remove(i2);
					return true;
				}
			}
		}
		return false;
	}


	private void fusionIsland(ArrayList<ArrayList<Position>> islands){
		for (int i = islands.size() - 1; i > 0; i--) {
        	for (int j = i - 1; j >= 0; j--){
				if(checkAllPos(islands.get(j),islands.get(i))){
					i = islands.size();
					break;
				}
			}
		}
		
	}

	/////
	private void setBiomes(Board board) throws InvalidPositionException {
		for(int x = 0; x<board.getXAxis(); x++){
			for(int y = 0; y<board.getYAxis(); y++){
				Position pos = new Position(x,y);
				if(board.isEmpty(pos)){
					board.putCellAt(pos,new Cell(Biome.SEA));
				}else{
					Biome randomBiome = BIOMES.get(RANDOM.nextInt(BIOMES.size()));
					board.getCellAt(pos).setBiome(randomBiome);		
				}
			}
		}
	}

	public ArrayList<ArrayList<Position>> getIslands(){
		return islands;
	}

	/////
	public void generateMap(Board board) throws InvalidPositionException{
		if (board.getXAxis() <= 0 || board.getYAxis() <= 0) {
	    	throw new IllegalArgumentException("Les dimensions du plateau doivent être positives.");
		}
		placeFields(board);
		setBiomes(board);
		fusionIsland(islands);
		// System.out.println(getIslands()); si vous voulez voir les iles
	}
}
