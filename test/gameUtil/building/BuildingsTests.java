package gameUtil.building;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import gameUtil.player.*;



public class BuildingsTests {
    
    private Farm farm;
    private Army army;
    private Harbor harbor;
    private ArmyCamp camp;
    private AgrHolding explo;
    @BeforeEach
	public void before() {
		farm = new Farm(new DemeterPlayer("Michel"));
        army = new Army(new AresPlayer("Michelle"));
        harbor = new Harbor(new DemeterPlayer("Michel"));
        camp = new ArmyCamp(new AresPlayer("Michelle"),0);
        explo = new AgrHolding(new DemeterPlayer("Michel"));
	}

    @Test
    public void goodCreationTestsFarm(){
        assertEquals(farm.getHarvestRate(),1);
        assertEquals(farm.getPlayer(),new DemeterPlayer("Michel"));
        assertEquals(farm.getName(),"Farm");
    }

    @Test
    public void goodCreationTestsArmy(){
        assertEquals(army.getHarvestRate(),1);
        assertEquals(army.getPlayer(),new AresPlayer("Michelle"));
        assertEquals(army.getName(),"Army");
        assertEquals(army.getNbSoldiers(),0);

    }

    @Test
    public void goodCreationTestsHarbor(){
        assertEquals(harbor.getHarvestRate(),0);
        assertEquals(harbor.getPlayer(),new DemeterPlayer("Michel"));
        assertEquals(harbor.getName(),"Harbor");
    }

    @Test
    public void goodCreationTestsArmyCamp(){
        assertEquals(camp.getHarvestRate(),2);
        assertEquals(camp.getPlayer(),new AresPlayer("Michelle"));
        assertEquals(camp.getName(),"Army Camp");
        assertEquals(camp.getNbSoldiers(),0);
    }

    @Test
    public void goodCreationTestsAgrHoldings(){
                
        assertEquals(explo.getHarvestRate(),2);
        assertEquals(explo.getPlayer(),new DemeterPlayer("Michel"));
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
