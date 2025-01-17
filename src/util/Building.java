
package util;


public class Building{
	private Player player;
	private int rate;


	
	public Building(Player player,int rate){
		this.rate = rate;
		this.player = player;
	}

	public getRate(){
		return this.rate;	
	}

	public getPlayer(){
		return this.player;
	}

	
}
