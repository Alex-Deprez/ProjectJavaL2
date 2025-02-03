package gameUtil.biome;

import gameUtil.resource.Resource;
import util.ConsoleColor;

/**
 * Represents different types of biomes, each with an associated resource and background color.
 */
public enum Biome {

    /** Sea biome */
    SEA("Sea", Resource.NONE, ConsoleColor.BLUE_BG),

    /** Forest biome */
    FOREST("Forest", Resource.WOOD, ConsoleColor.GREEN_BG),

    /** Pasturage biome */
    PASTURAGE("Pasturage", Resource.SHEEP, ConsoleColor.GREEN_BG_BRIGHT),

    /** Agricultural Field biome */
    AGR_FIELD("Agricultural Field", Resource.WHEAT, ConsoleColor.YELLOW_BG_BRIGHT),

    /** Mountain biome */
    MOUNTAIN("Mountain", Resource.ORE, ConsoleColor.YELLOW_BG);

    private String name;
    private Resource resource;
    private String bgColor;

    /**
     * Constructs a biome with the specified name, resource, and background color.
     * @param name     the name of the biome
     * @param resource the resource associated with the biome
     * @param bgColor  the background color representing the biome
     */
    private Biome(String name, Resource resource, String bgColor) {
        this.name = name;
        this.resource = resource;
        this.bgColor = bgColor;
    }

    /**
     * Gets the name of the biome.
     * @return the name of the biome
     */
    public String getName() {
        return this.name;
    }

    /**
     * Gets the resource associated with the biome.
     * @return the resource available in this biome
     */
    public Resource getResource() {
        return this.resource;
    }

    /**
     * Gets the background color associated with the biome.
     * @return the background color as a string
     */
    public String getBgColor() {
        return this.bgColor;
    }

    /**
     * Returns a string representation of the biome.
     * @return the biome's name followed by "biome"
     */
    public String toString() {
        return this.getName() + " biome";
    }
}