package util;

public class Building{
	
	protected Player player;
	protected int harvestRate;
	
	public Building(Player player, int harvestRate){
		this.harvestRate = harvestRate;
		this.player = player;
	}



	public getHarvestRate(){
		return this.harvestRate;	
	}

	public getPlayer(){
		return this.player;
	}
}