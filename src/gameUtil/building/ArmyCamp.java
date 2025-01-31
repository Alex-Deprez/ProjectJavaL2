package gameUtil.building;
import gameUtil.player.*;

/////
public class ArmyCamp extends Army{
    
    private static final int DEFAULT_HARVEST_RATE = 2;
    private static final int DEFAULT_NB_SOLDIERS = 0;
    private static final String DEFAULT_NAME = "Army Camp";

    /////
    public ArmyCamp(Player player){
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE, DEFAULT_NB_SOLDIERS);
    }
    
    /////
    protected ArmyCamp(Player player, int nbSoldiers){
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE, nbSoldiers);
    }
    
    /////
    protected ArmyCamp(Player player, String name, int harvestRate, int nbSoldiers){
        super(player, name, harvestRate, nbSoldiers);
    }
    
    

    /////
    public ArmyCamp upgrade(){
        return this;
    }
}