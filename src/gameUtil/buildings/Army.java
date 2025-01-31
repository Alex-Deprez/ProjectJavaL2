package gameUtil.buildings;
import static java.lang.Math.abs;
import gameUtil.players.*;

/////
public class Army extends Building{
	
	private static final int DEFAULT_HARVEST_RATE = 1;
	private static final int DEFAULT_NB_SOLDIERS = 0;
        
    private int nbSoldiers;

    /////
    public Army(Player player){
        super(player, DEFAULT_HARVEST_RATE);
        this.nbSoldiers = DEFAULT_NB_SOLDIERS;
        
    }
    /////
    protected Army(Player player, int harvestRate, int nbSoldiers){
        super(player, harvestRate);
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