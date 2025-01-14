// define PACKAGE
package util;




/* class description */
public class Tuile {
	private Position position;
	//private Batiment batiment;
	private Biomes biome;
    
	public Tuile(Position pos) {
		this.position = pos;  
		this.biome = Biomes.SEA;  
   }
    
    /** description (parameterized)
     * @param type description
     * @param type description
     */
	public Tuile(Position pos,Biomes biome) {
   	this.position = pos;   
 		this.biome = biome;
	}

    /**
     * description
     * @param name description
     * @return description (no need if type is void)
     * @throws Exception
     */
	public Biomes getBiome() {
        return this.biome;
   }
	public Position getPosition() {
        return position;
   }
	public Boolean is_empty() {
        return !(this.biome == null);
   }
	/*public Batiment getBatiment() {
        return this.batiment;
   }
	public void putBatiment(Batiment batiment) {
   	this.batiment = batiment;
   }*/
	/*Nous n'avons pas encore discuter de l'implementation des exploitations. Donc je met la méthode en
	todo*/	
	public void upBat(){
		//TODO
	}
}
