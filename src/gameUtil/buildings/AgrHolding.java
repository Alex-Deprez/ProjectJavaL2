package gameUtil.buildings;
import gameUtil.players.*;

public class AgrHolding extends Building{

    public AgrHolding(Player player){
        super(player,2);
    }

    public String toString(){
        return "This agriculture holding is owned by " + this.getPlayer().getName() + " and has an harvest rate of " + this.getHarvestRate();
    }

	@Override
	public Building upgrade() {
		// TODO Auto-generated method stub
		return null;
	}
}