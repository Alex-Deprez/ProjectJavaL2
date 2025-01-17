package util;

public class CreateMapMain{
	public static void main(String[] args){
		CreateMap create = new CreateMap();
		Board board = new Board(10,25);		
		try {		
			board = create.GenerateMap(10,25);
			System.out.println(board.displayableGrid());
		}
		catch(Exception e){
			System.out.println(e);
		}
	}
}
