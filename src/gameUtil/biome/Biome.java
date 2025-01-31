package gameUtil.biome;
import gameUtil.resources.Resource;
import util.ConsoleColor;

/////
public enum Biome {

    SEA("Sea",Resource.NONE,ConsoleColor.BLUE_BG),
    FOREST("Forest",Resource.WOOD,ConsoleColor.GREEN_BG),
    PASTURAGE("Pasturage",Resource.SHEEP,ConsoleColor.GREEN_BG_BRIGHT),
    AGR_FIELD("Agricultural Field",Resource.WHEAT,ConsoleColor.YELLOW_BG_BRIGHT),
    MOUNTAIN("Mountain",Resource.ORE,ConsoleColor.YELLOW_BG);
    
    private String name;
    private Resource resource;
    private String bgColor;

    /////
    private Biome(String name, Resource resource, String bgColor){
        this.name = name;
        this.resource = resource;
        this.bgColor = bgColor;
    }


    /////
    public String getName(){
        return this.name;
    }

    /////
    public Resource getResource(){
        return this.resource;
    }

    /////
    public String getBgColor(){
        return this.bgColor;
    }


    /////
    public String toString(){
        return this.getName() + "biome";
    }
}