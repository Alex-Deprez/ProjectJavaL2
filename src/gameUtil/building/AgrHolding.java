package gameUtil.building;
import gameUtil.player.*;

/////
public class AgrHolding extends Farm{
	
	private static final int DEFAULT_HARVEST_RATE = 2;
	private static final String DEFAULT_NAME = "Agricultural Holding";

	/////
	public AgrHolding(Player player){
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE);
    }
    
    /////
    protected AgrHolding(Player player, String name, int harvestRate){
        super(player, name, harvestRate);
    }

    /////
	public AgrHolding upgrade() {
		return this;
	}
}