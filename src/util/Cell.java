// define PACKAGE
package util;




/* class description */
public class Cell {
	private Building building;
	private Biome biome;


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
	
	public Boolean is_empty() {
        return this.building == null;
   }
	public Building getBuilding() {
        return this.building;
   }
	public void setBuilding(Building building) {
   	this.building = building;
   }
	/*Nous n'avons pas encore discuter de l'implementation des exploitations. Donc je met la méthode en
	todo*/
	public void upBuilding(){
		//TODO
	}
}

