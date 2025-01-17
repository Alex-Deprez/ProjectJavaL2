
package util;


public class Building{
	private Player player;
	private int rate;


	
	public Building(int rate, Player player){
		this.rate = rate;
		this.player = player;
	}

	public int getRate(){
		return this.rate;	
	}

	public Player getPlayer(){
		return this.player;
	}

	
}
