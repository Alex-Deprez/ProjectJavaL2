package util;

//import Board;

public class MapGenerator {
	
	private static final int SEA_FACTOR = 2/3;
	private static final int BIOME_MIN = 2;

	private static final Direction[] directions = {Direction.N, Direction.S, Direction.W, Direction.E};
	
    //private static final int CONSTANT = 8;    
	
	public Board generateBoard(int nbPlayers, int xAxis, int yAxis) {
		Board board = new Board(xAxis, yAxis);
		int nb_fields = xAxis * yAxis;

	}

	private boolean canPlaceCell(Position pos){
		return;
	}
    
	private Cell generateCell() {
		
	}
    
    
}