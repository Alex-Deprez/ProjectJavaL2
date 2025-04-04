package action;

import gameUtil.building.Army;
import gameUtil.building.Building;
import gameUtil.building.Farm;

import gameUtil.cost.EntitiesCost;
import gameUtil.listchooser.ChoosePositionUpgrade;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.Position;

import java.util.Arrays;
import java.util.List;

public class UpgradeBuilding extends Action{

    private final EntitiesCost<Building> buildingCost;
    /**
     * Create an Action UpgradeBuilding with a name
     *
     * @param name  the name of the Action
     * @param board
     */
    public UpgradeBuilding(String name, Board board, EntitiesCost<Building> upgradeCost) {
        super(name, board);
        this.buildingCost = upgradeCost;
    }
    //TODO : Rework comment on verifie les truc qui sont upgradable car la c'est en dur et c'est pas ce qu'on veux 
    public void execute(ConqueringPlayer player) throws Exception {
        Position position;
        List<Integer> options = Arrays.asList(1);
        Integer decision;
        InteractiveListChooser<Integer> chooser = new InteractiveListChooser<Integer>();

        do{
            System.out.println(player.getTerritory());
            decision = chooser.choose("\"Voulez vous vraiment améliorer un batiment ? :\"",options);
            if(decision == null){
                return ;
            }

            ChoosePositionUpgrade positionChooser = new ChoosePositionUpgrade();
            position = positionChooser.choose(board);


        }while((player.getTerritory().get(Army.INSTANCE) != null && !player.getTerritory().get(Army.INSTANCE).contains(position)) || (player.getTerritory().get(Farm.INSTANCE) != null && !player.getTerritory().get(Farm.INSTANCE).contains(position)));
        this.board.getCellAt(position).setBuilding(this.board.getCellAt(position).getBuilding().upgrade());
        this.buildingCost.buyEntity(player,this.board.getCellAt(position).getBuilding().generiqueInstance());
        System.out.println("Vous avez maintenant : " + this.board.getCellAt(position).getBuilding().getName());
    }

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        return player.getTerritory().containsKey(Army.INSTANCE) || player.getTerritory().containsKey(Farm.INSTANCE)  ;
    }
}
