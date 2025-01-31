package gameUtil.players;
import util.*;
import gameUtil.resources.*;

import java.util.*;

public abstract class ConqueringPlayer extends Player {
	
	private HashMap<TradeType,List<Position>> territory;
    private HashMap<Resource,Integer> inventory;
	
	public ConqueringPlayer(String name) {
		super(name);
		this.territory = new HashMap<>();
	    this.inventory = new HashMap<>();
	}
	
	/////
	public HashMap<TradeType,List<Position>> getTerritory(){
		return this.territory;
	}
	
	/////
	public HashMap<Resource,Integer> getInventory(){
		return this.inventory;
	}
	
	/////
    public String firstLetterName() {
        return ("" + this.getName().charAt(0)).toUpperCase();
    }
    
    /////
    public void addConqueredPosition(TradeType tradeType, Position position){
        this.territory.get(tradeType).add(position);
    }
    
    /////
    public void removeConqueredPosition(TradeType tradeType, Position position){
        this.territory.get(tradeType).remove(position);
    }
    
    /////
    public void upgradeConqueredPosition(TradeType b1, TradeType b2, Position position){
        this.removeConqueredPosition(b1,position);
        this.addConqueredPosition(b2,position);
    }
    
    /////
    public void addResource(Resource resource, Integer number){
    	this.updateResource(resource, number);
    }
    
    /////
    public void removeResource(Resource resource, Integer number){
        this.updateResource(resource, -number);
    }
    
    /////
    public void updateResource(Resource resource, Integer number){
    	HashMap<Resource,Integer> res = this.getInventory();
    	int nb = res.get(resource);
    	res.replace(resource, nb + (number));
    }
    
    //
    public boolean hasNecessaryResources(TradeType tradeType){
        // TODO verify if player has enough resources to trade for what he wants
    	return true;
    }

}
