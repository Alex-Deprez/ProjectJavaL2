package gameUtil.building;
import gameUtil.player.*;

/////
public class Harbor extends Building{
	
	private static final int DEFAULT_HARVEST_RATE = 0;
	private static final String DEFAULT_NAME = "Harbor";

    /////
    public Harbor(Player player){
        super(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE);
    }

	@Override
	public Building upgrade() {
		return this;
	}

}