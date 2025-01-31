package gameUtil.building;
import gameUtil.player.*;

/////
public class Harbor extends Building{
	private static final int harvestrate = 0;
    /////
   public Harbor(Player player){
        super(player,harvestrate);
    }
	public Building upgrade(){
		return this;
	}
}
