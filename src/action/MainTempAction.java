package action;

import action.builder.ArmyBuilder;
import action.builder.Builder;
import action.builder.FarmBuilder;
import action.builder.HarborBuilder;
import gameUtil.building.*;
import gameUtil.cost.*;
import action.builder.placementRule.DemeterRestriction;
import gameUtil.player.AresPlayer;
import map.GameMap;
import gameUtil.item.*;
import util.*;
import java.util.*;


// marche plus
public class MainTempAction {
    public static void main(String[] args) {
        List<Action> actionsOfTheGame = new ArrayList<>();
        AresPlayer j1 = new AresPlayer("alex",actionsOfTheGame);
        GameMap board = new GameMap(10,10);
        
        Position pos = null;
        j1.addItem(Wood.INSTANCE, 4);
        j1.addItem(Sheep.INSTANCE, 2);
        j1.addItem(Ore.INSTANCE, 1); 
        j1.addItem( Wheat.INSTANCE, 1);


        EntitiesCost<Building> costBuilding = new EntitiesCost<Building>();
        costBuilding.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        costBuilding.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));
        costBuilding.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));
        DemeterRestriction restriction = new DemeterRestriction();
        ArmyBuilder a1 = new ArmyBuilder(costBuilding,restriction);
        HarborBuilder h1 = new HarborBuilder(costBuilding,restriction);
        FarmBuilder f1 = new FarmBuilder(costBuilding,restriction);
        ArrayList<Builder> Liste = new ArrayList<Builder>(Arrays.asList(a1, h1, f1));

        Build placeB1= new Build("place",board,Liste,true);

        EntitiesCost<Consumable> costConsumable = new EntitiesCost<Consumable>();
        costConsumable.addCost(Thief.INSTANCE, new Cost(ADRequirements.THIEF.get()));
        costConsumable.addCost(Soldier.INSTANCE, new Cost(ADRequirements.SOLDIERS_5.get()));
        costConsumable.addCost(SecretWeapon.INSTANCE, new Cost(ADRequirements.SECRET_WEAPON.get()));

        
        Buy b1 = new Buy("buy", costConsumable);
        ArrayList<Resource> resources = new ArrayList<>(Arrays.asList(Wood.INSTANCE, Sheep.INSTANCE, Ore.INSTANCE, Wheat.INSTANCE));
        Exchange e1 = new Exchange("echange", board,resources );
        
        try {
            
            System.out.println(board.getBoard().displayableGrid());
            j1.displayInventory();
            if (placeB1.canExecute(j1)){
                placeB1.execute(j1);
            }
            
            if(e1.canExecute(j1)){
                e1.execute(j1);
            }
            

            if(e1.canExecute(j1)){
                e1.execute(j1);
            }
            if(b1.canExecute(j1)){
                b1.execute(j1);
            }
            j1.displayInventory();

            int cpt = 0;
            for(int i=0; i< board.getBoard().getXAxis(); i++){
                for(int j=0; j< board.getBoard().getYAxis(); j++){
                    if(!board.getBoard().getGrid()[i][j].fieldIsEmpty()){
                        cpt++;
                    }
                }
            }
            System.out.println("nombre de bâtiments sur la map est de " + cpt);
        }
        catch(Exception e) {
        	System.out.println("boo");
        	System.out.println(e);
        }
        
        EntitiesCost<Building> ecos = new EntitiesCost<Building>();
        ecos.addCost(Harbor.INSTANCE, new Cost(ADRequirements.HARBOR.get()));
        ecos.addCost(Farm.INSTANCE, new Cost(ADRequirements.FARM.get()));
        ecos.addCost(Army.INSTANCE, new Cost(ADRequirements.ARMY.get()));

        try {
            System.out.println(ecos.stringCost(board.getBoard().getCellAt(pos).getBuilding()));
        }
        catch(Exception e) {
            System.out.println(e);
        }
        System.out.println();
    }
}
