// define PACKAGE
package util;



/** Biome class */
public enum Biome {

    SEA("Sea",Resource.NONE/*,BLUE*/),
    FOREST("Forest",Resource.WOOD/*,GREEN*/),
    PASTURAGE("Pasturage",Resource.SHEEP/*,GOLD_YELLOW*/),
    AGR_FIELD("Agricultural Field",Resource.WHEAT/*,BRIGTH_GREEN*/),
    MOUNTAIN("Mountain",Resource.ORE/*,BROWN*/);
	
	// ATTRIBUTES
	private String name;
	private Resource resource;

	

    private Biome(String name, Resource resource/*, Color color*/){
        this.name = name;
        this.resource = resource;
        //this.color = color;
    }



    public String getName(){
        return this.name;
    }

    public Resource getResource(){
        return this.resource;
    }

    /*public Color getColor(){
        return this.color;
    }*/



    public String toString(){
        return this.getName() + "biome";
    }
}

