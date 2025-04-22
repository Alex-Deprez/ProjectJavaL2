package gameUtil.building;

import gameUtil.item.Soldier;
import gameUtil.listchooser.ChooseAmountArmy;
import gameUtil.player.*;
import static java.lang.Math.abs;


/**
 * Represents an Army building in the game.
 * An Army has a certain number of soldiers, generates resources with a default harvest rate and can be upgraded to an Army Camp.
 */
public class Army extends Building {
    
    private static final int DEFAULT_HARVEST_RATE = 1;
    private static final int DEFAULT_NB_SOLDIERS = 0;
    private static final String DEFAULT_NAME = "Army";
    public static final Army INSTANCE = new Army(null);
        
    private int nbSoldiers;

    /**
     * Constructs an Army building for the specified player with default values.
     * @param player the player who owns the Army
     */
    public Army(ConqueringPlayer player) {
        this(player, DEFAULT_NAME, DEFAULT_HARVEST_RATE, DEFAULT_NB_SOLDIERS);
    }
    
    /**
     * Constructs an Army with a specified player, name, harvest rate, and number of soldiers.
     * @param player      the player who owns the Army
     * @param name        the name of the Army
     * @param harvestRate the harvest rate of the Army
     * @param nbSoldiers  the number of soldiers in the Army
     */
    protected Army(ConqueringPlayer player, String name, int harvestRate, int nbSoldiers) {
        super(player, name, harvestRate);
        this.nbSoldiers = nbSoldiers;
    }

    /**
     * Returns the number of soldiers in the Army.
     * @return the number of soldiers
     */
    public int getNbSoldiers() {
        return this.nbSoldiers;
    }

    /**
     * Adds soldiers to the Army.
     * The number of soldiers added cannot be negative.
     * @param nb the number of soldiers to add
     */
    public void addSoldiers(int nb) {
        this.updateSoldiers(abs(nb));
    }

    /**
     * Removes soldiers from the Army.
     * The number of soldiers removed cannot be negative.
     * @param nb the number of soldiers to remove
     */
    public void removeSoldiers(int nb) {
        this.updateSoldiers(-abs(nb));
    }

    /**
     * Updates the number of soldiers in the Army.
     * @param nb the number of soldiers to update (can be positive or negative)
     */
    public void updateSoldiers(int nb) {
        this.nbSoldiers += nb;
        if(this.getNbSoldiers()<0){
            this.nbSoldiers = 0;
        }
    }

    /**
     * Create a new instance of an army by asking the player the amount of soldiers he want to deploy on this new army
     * @param player the player that will create a new army
     * @return the new army created
     */
    public Army newInstanceOf(ConqueringPlayer player) {
        ChooseAmountArmy chooseAmountArmy = new ChooseAmountArmy();
        int nbSoldiers;
        ((ConqueringPlayer) player).getInventory().replace(Soldier.INSTANCE,(player).getInventory().get(Soldier.INSTANCE) +1); //Le buy du Build se fait avant de choisir le nb de soldats donc on doit lui redonner un pour eviter qu'il en perde un de trop


        do{
            if(player.getInventory().get(Soldier.INSTANCE) < 5){

                System.out.println("Entrez le nombre de soldats que vous voulez ajouter à votre armée (1 à"+player.getInventory().get(Soldier.INSTANCE)+" ) :");
            }else{
            System.out.println("Entrez le nombre de soldats que vous voulez ajouter à votre armée (1 à 5 ) :");
        }
            nbSoldiers = chooseAmountArmy.choose(player);
        }while(nbSoldiers < 0 || nbSoldiers > 5);
        (player).getInventory().replace(Soldier.INSTANCE,(player).getInventory().get(Soldier.INSTANCE) - nbSoldiers );
        

        return new Army(player,this.getName(),this.getHarvestRate(),nbSoldiers);
    }

    /**
     * @return the instance of the entity
     */
    public Army generiqueInstance() {
        return INSTANCE;
    }
    
    /**
     * Upgrades the Army to an Army Camp.
     * @return the upgraded ArmyCamp
     */
    public ArmyCamp upgrade() {
        return new ArmyCamp(this.getPlayer(), this.getNbSoldiers());
    }
}

