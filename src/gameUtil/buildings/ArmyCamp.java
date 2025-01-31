package gameUtil.buildings;
import gameUtil.players.*;

/////
public class ArmyCamp extends Army{
	
	private static final int DEFAULT_HARVEST_RATE = 2;
	private static final int DEFAULT_NB_SOLDIERS = 0;

    /////
    public ArmyCamp(Player player){
        super(player, DEFAULT_HARVEST_RATE, DEFAULT_NB_SOLDIERS);
    }
    
    /////
    public ArmyCamp(Player player, int nbSoldiers){
        super(player, DEFAULT_HARVEST_RATE, nbSoldiers);
    }
    
    

    /////
    public ArmyCamp upgrade(){
        return this;
    }
}