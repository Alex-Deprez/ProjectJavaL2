package gameUtil.building;
import gameUtil.player.*;

/////
public class Farm extends Building{
	
	private static final int DEFAULT_HARVEST_RATE = 1;
	private static final String DEFAULT_NAME = "Farm";

    public Farm(Player player){
    	this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE);
    }
    
    protected Farm(Player player, String name, int harvestRate){
        super(player, name, harvestRate);
    }

    public String toString(){
        return "This farm is owned by " + this.getPlayer().getName() + " and has an harvest rate of " + this.getHarvestRate();
    }

    /////
    public AgrHolding upgrade(){
        return new AgrHolding(this.getPlayer());
    }
}