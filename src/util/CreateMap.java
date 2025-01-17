package util;
import java.util.*;


public class CreateMap {
	private final static int P_FIELDS = 3;
	private final static int NB_BIOME = 1;

	private Boolean canPlace(Board board, Position pos) throws InvalidPositionException{	
		return board.isInGrid(pos) && board.isEmpty(pos);
	}
	private Position posAlea(int xAxis, int yAxis){
		Random randomNumbers = new Random();
		return new Position(randomNumbers.nextInt(xAxis),randomNumbers.nextInt(yAxis));
	}
	private List<Direction> makeListDirection(){
		List<Direction> l = new ArrayList<Direction>();
		l.add(Direction.S);
		l.add(Direction.N);
		l.add(Direction.W);
		l.add(Direction.E);
		return(l);
 	}
	private List<Biome> makeListBiome(){
		List<Biome> l = new ArrayList<Biome>();
		l.add(Biome.FOREST);
		l.add(Biome.MOUNTAIN);
		l.add(Biome.PASTURAGE);
		l.add(Biome.AGR_FIELD);
		return(l);
 	}
	private Board setField(Board board) throws InvalidPositionException{
		int cpt = board.getXAxis() * board.getYAxis() /P_FIELDS  ;
		System.out.println(cpt);
		Position pos1;	
		Position pos2;	
		List<Direction> directionList = this.makeListDirection();		
		Boolean placed = false;		
		while(cpt > 1){
			pos1 = this.posAlea(board.getXAxis(), board.getYAxis());
			if(this.canPlace(board,pos1)){
				placed = false;
				Collections.shuffle(directionList);
				int i = 0;
				while(!placed && i < 4){
					pos2 = new Position(pos1.getX() + directionList.get(i).getDeltaX(), pos1.getY() + directionList.get(i).getDeltaY());
					i += 1;
					if(this.canPlace(board,pos2)){
						board.putCellAt(pos1,new Cell());
						board.putCellAt(pos2,new Cell());
						cpt = cpt -2;		
						placed = true;			
					}
				}
			}
		}
		return board;
	} 
	public Board GenerateMap(int xAxis, int yAxis) throws InvalidPositionException{
		Board board = new Board(xAxis, yAxis);
		board = setField(board);
		Position pos;
		List<Biome> biomeList = this.makeListBiome();	
		Random randomNumbers = new Random();
		int rand;
		for(int x = 0; x<xAxis; x++){
			for(int y = 0; y<yAxis; y++){
					pos = new Position(x,y);				
					if(board.isEmpty(pos)){
						board.putCellAt(pos,new Cell(Biome.SEA));
					}
					else{
						rand = randomNumbers.nextInt(4);
						board.getCellAt(pos).setBiome(biomeList.get(rand));		
					}
			}
		}
		return board;
	}
}
