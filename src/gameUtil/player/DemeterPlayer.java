package player;



public class DemeterPlayer extends ConqueringPlayer{

    //Objective objective;
    int nbPoints;

    public AresPlayer(String name){
        super(name);
        this.nbPoints = 30;
    }

    //getObjectives

    public int getNbPoints(){
        return this.nbPoints;

    }

}