package util;

/////
public abstract class Building {
	
	protected Player player;
	protected int harvestRate;
	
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
	public abstract Building upgrade();
}