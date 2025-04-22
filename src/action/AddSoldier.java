package action;


import gameUtil.building.*;
import gameUtil.item.Soldier;
import gameUtil.listchooser.ChooseAmountArmy;
import gameUtil.listchooser.ChoosePositionOfBuilding;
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
     * @param map the map of the game
     */
    public AddSoldier(String name, GameMap map) {
        super(name, map);
    }

    /**
     * Execute the addSoldier Action, will add a given number of soldier to a given army or armyCamp
     * @param player the player that will execute the action
     * @throws Exception
     */
    public void execute(ConqueringPlayer player) throws Exception {
        Position position;
        List<Integer> options = Arrays.asList(1);
        Integer decision;
        int nbSoldiers;
        InteractiveListChooser<Integer> chooser = new InteractiveListChooser<Integer>();
        String allPos;
        do{
            allPos = "";
            for(Building build : player.getTerritory().keySet()){
                for(Position pos : player.getTerritory().get(build)){
                    allPos += pos.toLetters();
                    allPos += " ";
                }


            }
            System.out.println(allPos);
            decision = chooser.choose("\"Voulez vous vraiment ajouter des soldats à un batiment ? :\"",options);
            if(decision == null){
                return ;
            }

            ChoosePositionOfBuilding ChoosePositionOfBuilding = new ChoosePositionOfBuilding();
            position = gameUtil.listchooser.ChoosePositionOfBuilding.choose(map.getBoard());


        }while(!player.getTerritory().get(Army.INSTANCE).contains(position));
        ChooseAmountArmy chooseAmountArmy = new ChooseAmountArmy();
        nbSoldiers = chooseAmountArmy.choose(player);
        ((Army) this.map.getBoard().getCellAt(position).getBuilding()).updateSoldiers(nbSoldiers);
        if(((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() > 5){
            this.map.getBoard().getCellAt(position).setBuilding(((Army) this.map.getBoard().getCellAt(position).getBuilding()).upgrade());
            player.upgradeConqueredPosition(Army.INSTANCE,ArmyCamp.INSTANCE,position);
        }

        (player).getInventory().replace(Soldier.INSTANCE,(player).getInventory().get(Soldier.INSTANCE) - nbSoldiers );
        System.out.println(this.map.getBoard().getCellAt(position).getBuilding().getName() + " a maintenant " +  ((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() + " soldats");
    }

    /**
     * Will add a random amount of soldier to a random army or armyCamp
     * @param player the player that will execute the action
     * @throws Exception
     */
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

            ChoosePositionOfBuilding ChoosePositionOfBuilding = new ChoosePositionOfBuilding();
            position = gameUtil.listchooser.ChoosePositionOfBuilding.choose(map.getBoard());


        }while(!player.getTerritory().get(Army.INSTANCE).contains(position));
        ChooseAmountArmy chooseAmountArmy = new ChooseAmountArmy();
        nbSoldiers = chooseAmountArmy.chooseRandom(player);
        ((Army) this.map.getBoard().getCellAt(position).getBuilding()).updateSoldiers(nbSoldiers);
        if(((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() > 5){
            this.map.getBoard().getCellAt(position).setBuilding(((Army) this.map.getBoard().getCellAt(position).getBuilding()).upgrade());
            player.upgradeConqueredPosition(Army.INSTANCE,ArmyCamp.INSTANCE,position);
        }

        (player).getInventory().replace(Soldier.INSTANCE,(player).getInventory().get(Soldier.INSTANCE) - nbSoldiers );
        System.out.println(this.map.getBoard().getCellAt(position).getBuilding().getName() + " a maintenant " +  ((Army) this.map.getBoard().getCellAt(position).getBuilding()).getNbSoldiers() + " soldats");
    }

    /**
     * Check if the player have at least one soldier in his inventory and if he got at least one army/ArmyCamp
     * @param player the player that will execute the action
     * @return boolean true if the conditions are fulfilled, false in the other case
     * @throws Exception
     */
    public boolean canExecute(ConqueringPlayer player) throws Exception {
        return player.getTerritory().containsKey(Army.INSTANCE) && player.getInventory().get(Soldier.INSTANCE) > 0;
    }
}
