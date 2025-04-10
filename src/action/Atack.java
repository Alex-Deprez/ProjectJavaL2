package action;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import gameUtil.building.Army;
import gameUtil.building.ArmyCamp;
import gameUtil.building.Building;

import gameUtil.item.SecretWeapon;


import gameUtil.listchooser.ChoosePositionUpgrade;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.ConqueringPlayer;
import util.Board;
import util.Position;

public class Atack extends Action{
    
    public Atack(String name, Board board) {
        super(name, board);
    }

    public void execute(ConqueringPlayer player) throws Exception {
        Position positionAtacked = null;
        Position position;
        if (!this.canExecute(player)) {
            System.out.println("You cannot execute this action.");
            return;
        }
        do{
            System.out.println("Choisissez la base qui va attaquer : ");
            position = ChoosePositionUpgrade.choose(board);
            System.out.println(position.toString()+ " est la position de l'armée qui va attaquer");
            List<Position> attacked = this.attackedPoition(position, player);
            if(attacked.size() > 0){
                InteractiveListChooser<Position> list = new InteractiveListChooser<Position>(); 
                positionAtacked = list.choose("Choose a position to attack", attacked); 
                System.out.println(positionAtacked.toString());
            }
        }while(positionAtacked == null);
        // faire les interactions d'attaques 
        Army army = (Army) this.board.getCellAt(position).getBuilding();
        Army armyAtacked = (Army) this.board.getCellAt(positionAtacked).getBuilding();
        

        System.out.println("L'armée de " + player.getName() + " attaque l'armée de " + armyAtacked.getPlayer().getName());
        int score = scores(army);
        int scoreadv = scores(armyAtacked);
        System.out.println("Score de l'armée de " + player.getName() + " : " + score);
        System.out.println("Score de l'armée de " + armyAtacked.getPlayer().getName() + " : " + scoreadv);
        if (score >scoreadv){
            System.out.println("You win the battle ! ");
            armyAtacked.removeSoldiers(1);
            if(armyAtacked.getNbSoldiers() == 0){
                System.out.println("The ennemy base is destroy ");
                this.board.getCellAt(positionAtacked).setBuilding(null);
                armyAtacked.getPlayer().removeConqueredPosition(armyAtacked.generiqueInstance(), positionAtacked);
                //Apres rework de la carte, ajouter de l'nelever de l'ile 
            }
        }else{
            System.out.println("You loose the battle ! ");
            army.removeSoldiers(1);
            if(army.getNbSoldiers() == 0){
                System.out.println("Your base is destroy ");
                this.board.getCellAt(position).setBuilding(null);
                player.removeConqueredPosition(army.generiqueInstance(), position);
                //Apres rework de la carte, ajouter de l'nelever de l'ile 
            }
        }
        
        
    }

    public boolean canExecute(ConqueringPlayer player) throws Exception {
        List<Position> p = player.getTerritory().get(Army.INSTANCE);
        if(p!= null){
            for (Position position : p) {
                if( this.attackedPoition(position, player).size()>0){
                    return true;
                }
            }
        }
        p= (player.getTerritory().get(ArmyCamp.INSTANCE));
        if (p != null){
            for (Position position : p) {
                if( this.attackedPoition(position, player).size()>0){
                    return true;
                }
            }
        }
        return false;
    }

    private List<Position> attackedPoition(Position position, ConqueringPlayer player) throws Exception {
        List<Position> attacked = new ArrayList<Position>();
            for (Position neighbor : this.board.getNeighbours(position)) {
                Building building = this.board.getCellAt(neighbor).getBuilding();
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
