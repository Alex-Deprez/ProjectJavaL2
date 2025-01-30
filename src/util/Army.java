package util;
import static java.lang.Math.abs;
//import util.player;

/////
public class Army extends Building{
        
    private int nbSoldiers;

    /////
    public Army(Player player, int nbSoldier){
        super(player, 1);
        this.nbSoldiers = 0;
        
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