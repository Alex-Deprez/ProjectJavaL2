package map;

import util.Board;

/////
public class CreateMapMain{

	private static final int MIN_X = 0;
	private static final int MIN_Y = 0;
	private static final int MAX_X = 52;
	private static final int MAX_Y = 52;

	/////
	public static void usage() {
      System.out.println("Usage: java CreateMapMain <xAxis> <yAxis>");
      System.out.println("  où <xAxis>(int>0) et <yAxis>(int>0) correspondent aux longueurs des axes x et y du plateau.");
      System.exit(0);
    }
	
	/////
	public static void main(String[] args){

		// Check if two player names are provided
      	if (args.length != 2) {
        	CreateMapMain.usage();
      	}
      	
      	int x = 7;
      	int y = 6;
      	try {
      		x = Integer.parseInt(args[0]);
			y = Integer.parseInt(args[1]);
			if (x <= MIN_X || MAX_X < x || y <= MIN_Y || MAX_Y < y){
				CreateMapMain.usage();
			}
      	} catch (NumberFormatException e) {
      		CreateMapMain.usage();
      	}

		CreateMap create = new CreateMap();
		
		Board board = new Board(x,y);

		try {		
			create.generateMap(board);
			System.out.println(board.displayableGrid());
			System.out.println(create.getIslands());

		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}