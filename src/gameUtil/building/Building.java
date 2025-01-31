package gameUtil.building;
import gameUtil.player.*;

/////
public abstract class Building {
	
	private Player player;
	private int harvestRate;
	private String name;
	
	/////
	protected Building(Player player, String name, int harvestRate){
		this.player = player;
		this.name = name;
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
	
	/////
	public String getName(){
		return this.name;	
	}

	
	
	public abstract Building upgrade();
	
    
    
    /////
    public String toString(){
        return "This " + this.getName() + " is owned by " + this.getPlayer().getName() + " and has an harvest rate of " + this.getHarvestRate();
    }
}