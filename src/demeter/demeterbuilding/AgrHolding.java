package demeter.demeterbuilding;
import util.Building;

public class AgrHolding extends Building{

    public AgrHolding(Player player){
        super(player,2);
    }

    public String toString(){
        return "This agriculture holding is owned by " + this.player + " and have an harvest rate of 2";
    }
}