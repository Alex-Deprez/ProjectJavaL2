package action;


import gameUtil.building.Building;


import gameUtil.cost.EntitiesCost;
import gameUtil.listchooser.ChoosePositionOfBuilding;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;
import util.ConvertCoordinates;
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
     * @param map the map of the game
     */
    public UpgradeBuilding(String name, GameMap map, EntitiesCost<Building> upgradeCost,List<Building> upgradableBuildings) {
        super(name, map);
        this.buildingCost = upgradeCost;
        this.upgradableBuildings = upgradableBuildings;
    }

    /**
     * Execute the upgrade building for the player, ask the coordinates of an upgradable building and ask for confirmation
     * @param player the player that will execute the action
     * @throws Exception
     */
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
                        allPos += ConvertCoordinates.toLetters(pos.getX(), pos.getY());
                    }
                    System.out.println(allPos);

                }
            }
            decision = chooser.choose("\"Voulez vous vraiment améliorer un batiment ? :\"",options);
            if(decision == null){
                return ;
            }

            
            position =  ChoosePositionOfBuilding.choose(map.getBoard());


        }while(!this.upgradableBuildings.contains(this.map.getBoard().getCellAt(position).getBuilding()) && this.map.getBoard().getCellAt(position).getBuilding().getPlayer() != player);

        player.destroy(map.getBoard().getCellAt(position).getBuilding().generiqueInstance(),position,map.getIslandName(position));
        this.map.getBoard().getCellAt(position).setBuilding(this.map.getBoard().getCellAt(position).getBuilding().upgrade());
        this.buildingCost.buyEntity(player,this.map.getBoard().getCellAt(position).getBuilding().generiqueInstance());
        player.conquer(map.getBoard().getCellAt(position).getBuilding().generiqueInstance(),position,map.getIslandName(position));
        System.out.println("Vous avez maintenant : " + this.map.getBoard().getCellAt(position).getBuilding().getName());
    }

    /**
     * Check if the player have at least one upgradable building
     * @param player the player that will execute the action
     * @return boolean true if the conditions are fulfilled, false in the other case
     * @throws Exception
     */
    public boolean canExecute(ConqueringPlayer player) throws Exception {
        for (Building building : player.getTerritory().keySet()){
            if(this.upgradableBuildings.contains(building)){
                return true;
            }
        }
        return false;
    }
}
