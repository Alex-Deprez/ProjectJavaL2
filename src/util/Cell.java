// define PACKAGE
package util;



/* Cell class */
public class Cell {
	
	// ATTRIBUTES
    private Position position;
	//private Building building;
	private Biome biome;
    
	public Cell(Position pos) {
		this.position = pos;
		this.biome = null;
   }
    
    /** description (parameterized)
     * @param type description
     * @param type description
     */
	public Cell(Position pos,Biome biome) {
		this.position = pos;
 		this.biome = biome;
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
	public Position getPosition() {
        return position;
    }
	public Boolean is_empty() {
        return !(this.biome == null);
    }
	/*public Batiment getBuilding() {
        return this.building;
    }
	public void putBatiment(Building building) {
		this.building = building;
    }*/
	/*Nous n'avons pas encore discuter de l'implementation des exploitations. Donc je met la méthode en
	todo*/	
	public void upBuilding(){
		//TODO
	}
}
