package gameUtil.building;
import gameUtil.player.*;
import static java.lang.Math.abs;

/////
public class Army extends Building{
    
    private static final int DEFAULT_HARVEST_RATE = 1;
    private static final int DEFAULT_NB_SOLDIERS = 0;
    private static final String DEFAULT_NAME = "Army";
        
    private int nbSoldiers;

    /////
    public Army(Player player){
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE, DEFAULT_NB_SOLDIERS);
        
    }
    
    /////
    protected Army(Player player, String name, int harvestRate, int nbSoldiers){
        super(player, name, harvestRate);
        this.nbSoldiers = nbSoldiers;
    }

    /////
    public int getNbSoldiers(){
        return this.nbSoldiers;
    }



    /////
    public void addSoldiers(int nb){
        this.updateSoldiers(abs(nb));
    }

    /////
    public void removeSoldiers(int nb){
        this.updateSoldiers(-abs(nb));
    }

    /////
    private void updateSoldiers(int nb){
        this.nbSoldiers += nb;
    }

    /////
    public ArmyCamp upgrade(){
        return new ArmyCamp(this.getPlayer(), this.getNbSoldiers());
    }
}