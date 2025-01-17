// define PACKAGE
package util;



/* Cell class */
public class Cell {
	
	// ATTRIBUTES
	private Building building;
	private Biome biome;

	public Cell() {
		this.biome = null;
		this.building = null;

	}	
    
    /** description (parameterized)
     * @param type description
     * @param type description
     */
	public Cell(Biome biome) {
		this.biome = biome;
		this.building = null;

	}

    /**
     * description
     * @param name description
     * @return description (no need if type is void)
     * @throws Exception
     */
	public Biome getBiome() {
        return this.biome;
    }
	public void setBiome(Biome biome){
		this.biome = biome;
	}
    public Building getBuilding() {
        return this.building;
    }

    public void setBuilding(Building building) {
   		this.building = building;
    }
	
	public Boolean is_empty() {
        return this.building == null;
    }
	
	/*Nous n'avons pas encore discuter de l'implementation des exploitations. Donc je met la méthode en
	todo*/	
	/*public void upBuilding(){
		//TODO
	}*/
}

