package action;


import gameUtil.building.*;
import gameUtil.item.Soldier;
import gameUtil.listchooser.ChooseAmountArmy;
import gameUtil.listchooser.ChoosePositionUpgrade;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.listchooser.RandomListChooser;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.Position;

import java.util.Arrays;
import java.util.List;

public class AddSoldier extends Action{
    /**
     * Create an Action with a name
     *
     * @param name  the name of the Action
     * @param map
     */
    public AddSoldier(String name, GameMap map) {
        super(name, map);
    }

    public void execute(ConqueringPlayer player) throws Exception {
        Position position;
        List<Integer> options = Arrays.asList(1);
        Integer decision;
        int nbSoldiers;
        InteractiveListChooser<Integer> chooser = new InteractiveListChooser<Integer>();

        do{
            System.out.println(player.getTerritory());
            decision = chooser.choose("\"Voulez vous vraiment ajouter des soldats à un batiment ? :\"",options);
            if(decision == null){
                return ;
            }

            ChoosePositionUpgrade choosePositionUpgrade = new ChoosePositionUpgrade();
            position = choosePositionUpgrade.choose(map.getBoard());


        }while(!player.getTerritory().get(Army.INSTANCE).contains(position));
        ChooseAmountArmy chooseAmountArmy = new ChooseAmountArmy();
        nbSoldiers = chooseAmountArmy.choose(player);
        ((Army) this.map.getBoard().getCellAt(position).getBuilding()).updateSoldiers(nbSoldiers);
        if(((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() > 5){
            this.map.getBoard().getCellAt(position).setBuilding(((Army) this.map.getBoard().getCellAt(position).getBuilding()).upgrade());
            player.addConqueredPosition(ArmyCamp.INSTANCE,position);
            player.removeConqueredPosition(Army.INSTANCE,position);
        }

        (player).getInventory().replace(Soldier.INSTANCE,(player).getInventory().get(Soldier.INSTANCE) - nbSoldiers );
        System.out.println(this.map.getBoard().getCellAt(position).getBuilding().getName() + " a maintenant " +  ((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() + " soldats");
    }

    public void executeRandom(ConqueringPlayer player) throws Exception {
        Position position;
        List<Integer> options = Arrays.asList(1);
        Integer decision;
        int nbSoldiers;
        RandomListChooser<Integer> chooser = new RandomListChooser<Integer>();

        do{
            System.out.println(player.getTerritory());
            decision = chooser.choose("\"Voulez vous vraiment ajouter des soldats à un batiment ? :\"",options);
            if(decision == null){
                return ;
            }

            ChoosePositionUpgrade choosePositionUpgrade = new ChoosePositionUpgrade();
            position = choosePositionUpgrade.choose(map.getBoard());


        }while(!player.getTerritory().get(Army.INSTANCE).contains(position));
        ChooseAmountArmy chooseAmountArmy = new ChooseAmountArmy();
        nbSoldiers = chooseAmountArmy.chooseRandom(player);
        ((Army) this.map.getBoard().getCellAt(position).getBuilding()).updateSoldiers(nbSoldiers);
        if(((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() > 5){
            this.map.getBoard().getCellAt(position).setBuilding(((Army) this.map.getBoard().getCellAt(position).getBuilding()).upgrade());
            player.addConqueredPosition(ArmyCamp.INSTANCE,position);
            player.removeConqueredPosition(Army.INSTANCE,position);
        }

        (player).getInventory().replace(Soldier.INSTANCE,(player).getInventory().get(Soldier.INSTANCE) - nbSoldiers );
        System.out.println(this.map.getBoard().getCellAt(position).getBuilding().getName() + " a maintenant " +  ((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() + " soldats");
    }

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        return player.getTerritory().containsKey(Army.INSTANCE) && player.getInventory().get(Soldier.INSTANCE) > 0;
    }
}
