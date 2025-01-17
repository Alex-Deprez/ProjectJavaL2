package ares;
import util.Building;

public class Camp extends Building{

    private int SoldierIn;
    public Camp(Player player){
        super(player, 0);
        this.SoldierIn= 0;
    }

    public addSoldier(){
        this.SoldierIn +=1;
    }
    
}
