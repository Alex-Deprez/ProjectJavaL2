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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UpgradeBuilding extends Action{

    private final EntitiesCost<Building> buildingCost;
    private final List<Building> upgradableBuildings;
    /**
     * Create an Action UpgradeBuilding with a name
     *
     * @param name  the name of the Action
     * @param board
     */
    public UpgradeBuilding(String name, Board board, EntitiesCost<Building> upgradeCost,List<Building> upgradableBuildings) {
        super(name, board);
        this.buildingCost = upgradeCost;
        this.upgradableBuildings = upgradableBuildings;
    }
    public void execute(ConqueringPlayer player) throws Exception {
        Position position;
        List<Integer> options = Arrays.asList(1);
        Integer decision;
        InteractiveListChooser<Integer> chooser = new InteractiveListChooser<Integer>();

        do{
            System.out.println("Batiments pouvant être améliorés : ");
            String allPos;
            for (Building building : upgradableBuildings){
                if(player.getTerritory().containsKey(building)){
                    allPos = "";
                    List<Position> posForBuilding = new ArrayList<>(player.getTerritory().get(building));
                    System.out.println(building);
                    for(Position pos : posForBuilding){
                        allPos += "[" + (char) (pos.getX() + 65) + " " + (char) (pos.getY() + 65) +"]  ";
                    }
                    System.out.println(allPos);

                }
            }
            decision = chooser.choose("\"Voulez vous vraiment améliorer un batiment ? :\"",options);
            if(decision == null){
                return ;
            }

            ChoosePositionUpgrade positionChooser = new ChoosePositionUpgrade();
            position = positionChooser.choose(board);


        }while(!this.upgradableBuildings.contains(this.board.getCellAt(position).getBuilding()) && this.board.getCellAt(position).getBuilding().getPlayer() != player);

        this.board.getCellAt(position).setBuilding(this.board.getCellAt(position).getBuilding().upgrade());
        this.buildingCost.buyEntity(player,this.board.getCellAt(position).getBuilding().generiqueInstance());
        System.out.println("Vous avez maintenant : " + this.board.getCellAt(position).getBuilding().getName());
    }

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        for (Building building : player.getTerritory().keySet()){
            if(this.upgradableBuildings.contains(building)){
                return true;
            }
        }
        return false;
    }
}
