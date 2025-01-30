package util;
//import util.player;

/////
public class ArmyCamp extends Building{

    private int nbSoldier;

    /////
    public ArmyCamp(Player player, int nbSoldier){
        super(player, 2);
        this.nbSoldier = nbSoldier;
    }
    
    

    /////
    public Building upgrade(){
        return this;
    }
}