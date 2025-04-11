package action;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import gameUtil.building.Army;
import gameUtil.building.ArmyCamp;
import gameUtil.building.Building;

import gameUtil.item.SecretWeapon;


import gameUtil.listchooser.ChoosePositionOfBuilding;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.ConqueringPlayer;
import map.GameMap;

import util.Position;

public class Attack extends Action{
    
    public Attack(String name, GameMap map) {
        super(name, map);
    }

    public void execute(ConqueringPlayer player) throws Exception {
        Position positionAttacked = null;
        Position position;
        if (!this.canExecute(player)) {
            System.out.println("You cannot execute this action.");
            return;
        }
        do{
            System.out.println("Choisissez la base qui va attaquer : ");
            position = ChoosePositionOfBuilding.choose(map.getBoard());
            List<Position> attacked = this.attackedPosition(position, player);
            if(attacked.size() > 0){
                InteractiveListChooser<Position> list = new InteractiveListChooser<Position>(); 
                positionAttacked = list.choose("Choose a position to attack", attacked);
                System.out.println(positionAttacked.toString());
            }
        }while(positionAttacked == null);
        System.out.println(position.toString()+ " est la position de l'armée qui va attaquer");
        Army army = (Army) this.map.getBoard().getCellAt(position).getBuilding();
        System.out.println("You have " + nbDes(army));
        Army armyAttacked = (Army) this.map.getBoard().getCellAt(positionAttacked).getBuilding();
        System.out.println(armyAttacked.getPlayer().getName() +" have " + nbDes(armyAttacked));
        

        System.out.println("L'armée de " + player.getName() + " attaque l'armée de " + armyAttacked.getPlayer().getName());
        int score = scores(army);
        int scoreadv = scores(armyAttacked);
        System.out.println("Score de l'armée de " + player.getName() + " : " + score);
        System.out.println("Score de l'armée de " + armyAttacked.getPlayer().getName() + " : " + scoreadv);
        if (score >scoreadv){
            System.out.println("You win the battle ! ");
            armyAttacked.removeSoldiers(1);
            if(armyAttacked.getNbSoldiers() == 0){
                System.out.println("The ennemy base got destroyed ");
                this.map.getBoard().getCellAt(positionAttacked).setBuilding(null);
                armyAttacked.getPlayer().destroy(armyAttacked, positionAttacked,map.getIslandName(positionAttacked));
            }
        }else{
            System.out.println("You lose the battle ! ");
            army.removeSoldiers(1);
            if(army.getNbSoldiers() == 0){
                System.out.println("Your base got destroyed ");
                this.map.getBoard().getCellAt(position).setBuilding(null);
                player.destroy(armyAttacked, position, map.getIslandName(position));
               //idem
            }
        }
        
        
    }

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        List<Position> p = player.getTerritory().get(Army.INSTANCE);
        if(p!= null){
            for (Position position : p) {
                if( this.attackedPosition(position, player).size()>0){
                    return true;
                }
            }
        }
        p= (player.getTerritory().get(ArmyCamp.INSTANCE));
        if (p != null){
            for (Position position : p) {
                if( this.attackedPosition(position, player).size()>0){
                    return true;
                }
            }
        }
        return false;
    }

    private List<Position> attackedPosition(Position position, ConqueringPlayer player) throws Exception {
        List<Position> attacked = new ArrayList<Position>();
            for (Position neighbor : this.map.getBoard().getNeighbours(position)) {
                Building building = this.map.getBoard().getCellAt(neighbor).getBuilding();
                if (building != null && !building.getPlayer().equals(player)) {
                    if(building instanceof Army) {
                        attacked.add(neighbor);
                    } else if (building instanceof ArmyCamp) {
                        attacked.add(neighbor);
                    }
                }
            }
        return attacked;
    }

    private int nbDes(Army building){
        int nbDes = 0;
        int  NbSoldier = building.getNbSoldiers();
        if(NbSoldier < 4 && NbSoldier > 0){
            nbDes += 1;
        }else if(NbSoldier < 8){
            nbDes += 2;
        }else{
            nbDes += 3;
        }
        if (building.getPlayer().getInventory().get(SecretWeapon.INSTANCE) != null){
            InteractiveListChooser<String> list = new InteractiveListChooser<String>();
            String rep = list.choose("Voulez vous utilisé une armes secrete ? ",new ArrayList<>(Arrays.asList("Oui")));
            if(rep != null){
                nbDes++;
                building.getPlayer().removeItem(SecretWeapon.INSTANCE,1 );
            }
        }
        
        return nbDes;
    }

    private int scores(Army building){
        int score = 0;
        for (int i =0; i < nbDes(building); i++){
            score += Math.floor(Math.random() * 6 + 1);
        }
        return score;
    }
}
