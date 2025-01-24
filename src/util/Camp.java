package util;
//import util.player;

public class Camp extends Building{

    private int soldierIn;
    public Camp(Player player,int nbSoldier){
        super(player, 2);
        this.soldierIn = nbSoldier;
    }

    public void addSoldier(int nb){
        if(this.soldierIn+nb>5){
            this.soldierIn +=nb;
            
        }
            
    }
    
    public Building upgrade(){
        return this;
    }   
    
}
