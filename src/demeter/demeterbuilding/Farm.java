package demeter.demeterbuilding;
import util.Building;

public class Farm extends Building{

    public Farm(Player player){
        super(player,1);
    }

    public String toString(){
        return "This farm is owned by " + this.getPlayer().getName() + " and has an harvest rate of " + this.getHarvestRate();
    }
}