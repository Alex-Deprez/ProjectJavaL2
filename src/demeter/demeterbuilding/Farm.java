package demeter.demeterbuilding;
import util.Building;

public class Farm extends Building{

    public Farm(Player player){
        super(player,1);
    }

    public String toString(){
        return "This farm is owned by " + this.player + " and have an harvest rate of 1";
    }
}