package player;

import util.*;
import gameUtil.item.*;
import java.util.*;

public class AresPlayer extends ConqueringPlayer{

    //Objective objective;
    int nbSoldiers;

    public AresPlayer(String name){
        super(name);
        this.nbSoldiers = 30;
    }

    //getObjectives

    public int getNbSoldiers(){
        return this.nbSoldiers;

    }

}