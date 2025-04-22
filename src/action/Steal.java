package action;

import gameUtil.cost.EntitiesCost;
import gameUtil.item.Consumable;
import gameUtil.item.Resource;
import gameUtil.item.Thief;
import gameUtil.listchooser.InteractiveListChooser;
import gameUtil.player.ConqueringPlayer;


import java.util.Arrays;
import java.util.List;

public class Steal extends Action{

    private final List<? extends ConqueringPlayer> allPlayers;
    private final List<Resource> resourcesInGame;

    /**
     * Create the action Steal
     * @param name name of the action steal
     * @param allPlayers the list of all players
     * @param resourcesInGame the list of all resources of the game
     */
    public Steal(String name, List<? extends ConqueringPlayer> allPlayers, List<Resource> resourcesInGame) {
        super(name, null);
        this.allPlayers = allPlayers;
        this.resourcesInGame = resourcesInGame;
    }

    /**
     * Will execute the Steal action for the player, ask the player which resource he want to steal to every players
     * @param stealer the player that will execute the action
     * @throws Exception
     */
    public void execute(ConqueringPlayer stealer) throws Exception {
        InteractiveListChooser<Integer> chooser = new InteractiveListChooser<Integer>();
        InteractiveListChooser<Resource> chooseResource = new InteractiveListChooser<Resource>();
        List<Integer> options = List.of(1);
        Integer decision;
        decision = chooser.choose("\"Voulez vous vraiment voler ? :\"",options);
        if(decision == null){
            return ;
        }

        Resource resourceToSteal;
        resourceToSteal = chooseResource.choose("Quelle resource voulez vous voler ? : ",this.resourcesInGame);
        if (resourceToSteal == null){
            return;
        }
        for(ConqueringPlayer player : this.allPlayers){
            if (player != stealer){
                stealer.addItem(resourceToSteal,player.getInventory().get(resourceToSteal));
                player.removeItem(resourceToSteal,player.getInventory().get(resourceToSteal));
            }
        }
        stealer.removeItem(Thief.INSTANCE,1);


    }

    /**
     * Check if the player have a thief in his inventory
     * @param player the player that will execute the action
     * @return boolean true if the conditions are fulfilled, false in the other case
     * @throws Exception
     */
    public boolean canExecute(ConqueringPlayer player) throws Exception {
        return player.getInventory().containsKey(Thief.INSTANCE) && player.getInventory().get(Thief.INSTANCE) > 0;
    }
}
