package gameUtil.building;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import gameUtil.player.*;
import util.*;


public class BuildingsTests {
    
    private Farm farm;
    private Army army;
    private Harbor harbor;
    private ArmyCamp camp;
    private AgrHolding explo;
    @BeforeEach
	public void before() {
		farm = new Farm(null);
        army = new Army(null);
        harbor = new Harbor(null);
        camp = new ArmyCamp(null,3);
        explo = new AgrHolding(null);
	}

    @Test
    public void goodCreationTestsFarm(){
        assertEquals(farm.getHarvestRate(),1);
        assertEquals(farm.getPlayer(),null);
        assertEquals(farm.getName(),"Farm");
    }

    @Test
    public void goodCreationTestsArmy(){
        assertEquals(army.getHarvestRate(),1);
        assertEquals(army.getPlayer(),null);
        assertEquals(army.getName(),"Army");
        assertEquals(army.getNbSoldiers(),0);

    }

    @Test
    public void goodCreationTestsHarbor(){
        assertEquals(harbor.getHarvestRate(),0);
        assertEquals(harbor.getPlayer(),null);
        assertEquals(harbor.getName(),"Harbor");
    }

    @Test
    public void goodCreationTestsArmyCamp(){
        assertEquals(camp.getHarvestRate(),2);
        assertEquals(camp.getPlayer(),null);
        assertEquals(camp.getName(),"Army Camp");
        assertEquals(camp.getNbSoldiers(),0);
    }

    @Test
    public void goodCreationTestsAgrHoldings(){
                
        assertEquals(explo.getHarvestRate(),2);
        assertEquals(explo.getPlayer(),null);
        assertEquals(explo.getName(),"Agricultural Holding");
    }

    @Test 
    public void upgradeTestsFarm(){
        farm=farm.upgrade();


        assertEquals(farm.getName(),"Agricultural Holding");
        assertEquals(farm.getHarvestRate(),2);
    }

    @Test
    public void upgradeArmyWithoutSoldiers(){
        army=army.upgrade();
            
        assertEquals(army.getName(),"Army Camp");
        assertEquals(army.getHarvestRate(),2);
        assertEquals(army.getNbSoldiers(),0);
    }
    @Test
    public void addAndRemoveSoldiers(){
        army.addSoldiers(3);
        assertEquals(army.getNbSoldiers(),3);
        army.removeSoldiers(2);
        assertEquals(army.getNbSoldiers(),1);
        army.removeSoldiers(2);
        assertEquals(army.getNbSoldiers(),0);
    }

    @Test
    public void upgradeArmyWithSoldiers(){
        army.addSoldiers(3);
        army=army.upgrade();
        assertEquals(army.getName(),"Army Camp");
        assertEquals(army.getHarvestRate(),2);
        assertEquals(army.getNbSoldiers(),3);
    }
}
