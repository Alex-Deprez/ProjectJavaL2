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

	/////
	public void generateMap(Board board) throws InvalidPositionException{
		if (board.getXAxis() <= 0 || board.getYAxis() <= 0) {
	    	throw new IllegalArgumentException("Les dimensions du plateau doivent être positives.");
		}
		placeFields(board);
		setBiomes(board);
	}
}
