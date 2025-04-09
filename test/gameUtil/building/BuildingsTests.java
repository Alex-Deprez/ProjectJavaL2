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
    private DemeterPlayer Alice;
    private AresPlayer Bob;
    
    @BeforeEach
	public void before() {
    	Alice = new DemeterPlayer("Alice",null);
    	Bob = new AresPlayer("Bob",null);
		farm = new Farm(Alice);
        army = new Army(Bob);
        harbor = new Harbor(Alice);
        camp = new ArmyCamp(Bob,0);
        explo = new AgrHolding(Alice);
	}

    @Test
    public void goodCreationTestsFarm(){
        assertEquals(1, farm.getHarvestRate());
        assertEquals(Alice, farm.getPlayer());
        assertEquals("Farm", farm.getName());
    }

    @Test
    public void goodCreationTestsArmy(){
        assertEquals(1, army.getHarvestRate());
        assertEquals(Bob, army.getPlayer());
        assertEquals("Army", army.getName());
        assertEquals(0, army.getNbSoldiers());

    }

    @Test
    public void goodCreationTestsHarbor(){
        assertEquals(1, harbor.getHarvestRate());
        assertEquals(Alice, harbor.getPlayer());
        assertEquals("Harbor", harbor.getName());
    }

    @Test
    public void goodCreationTestsArmyCamp(){
        assertEquals(2, camp.getHarvestRate());
        assertEquals(Bob, camp.getPlayer());
        assertEquals("Army Camp", camp.getName());
        assertEquals(0, camp.getNbSoldiers());
    }

    @Test
    public void goodCreationTestsAgrHoldings(){
                
        assertEquals(2, explo.getHarvestRate());
        assertEquals(Alice, explo.getPlayer());
        assertEquals("Agricultural Holding", explo.getName());
    }

    @Test 
    public void upgradeTestsFarm(){
        farm=farm.upgrade();


        assertEquals("Agricultural Holding", farm.getName());
        assertEquals(2, farm.getHarvestRate());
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
        assertEquals(3, army.getNbSoldiers());
        army.removeSoldiers(-2);
        assertEquals(1, army.getNbSoldiers());
        army.removeSoldiers(2);
        assertEquals(0, army.getNbSoldiers());
    }

    @Test
    public void upgradeArmyWithSoldiers(){
        army.addSoldiers(3);
        army=army.upgrade();
        assertEquals("Army Camp", army.getName());
        assertEquals(2, army.getHarvestRate());
        assertEquals(3, army.getNbSoldiers());
    }
}
