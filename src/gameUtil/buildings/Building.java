package gameUtil.buildings;
import gameUtil.players.*;

/////
public abstract class Building {
	
	protected Player player;
	protected int harvestRate;
	
	/////
	public Building(Player player, int harvestRate){
		this.player = player;
		this.harvestRate = harvestRate;
	}

	/////
	public Player getPlayer(){
		return this.player;
	}

	/////
	public int getHarvestRate(){
		return this.harvestRate;	
	}

	
	public abstract Building upgrade();
}