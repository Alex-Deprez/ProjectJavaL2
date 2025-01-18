package util;

/////
public class Building{
	
	private Player player;
	private int harvestRate;
	
	/////
	public Building(Player player, int harvestRate){
		this.harvestRate = harvestRate;
		this.player = player;
	}



	/////
	public int getHarvestRate(){
		return this.harvestRate;	
	}

	/////
	public Player getPlayer(){
		return this.player;
	}
}