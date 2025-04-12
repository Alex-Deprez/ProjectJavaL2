package util;

import gameUtil.biome.*;
import gameUtil.building.*;


/**
 * Represents a cell composed of a biome and optionally a building.
 */
public class Cell {
    
    private Building building;
    private Biome biome;

    /**
     * Constructs a Cell with no biome and no building.
     */
    public Cell() {
        this(null);
    }

    /**
     * Constructs a Cell with the specified biome and no building.
     * @param biome the biome to set for the cell
     */
    public Cell(Biome biome) {
        this.biome = biome;
        this.building = null;
    }

    /**
     * Gets the biome of the cell.
     * @return the biome of the cell
     */
    public Biome getBiome() {
        return this.biome;
    }

    /**
     * Gets the building present in the cell.
     * @return the building in the cell, or null if none exists
     */
    public Building getBuilding() {
        return this.building;
    }

    /**
     * Sets the biome of the cell.
     * @param biome the new biome to set
     */
    public void setBiome(Biome biome) {
        this.biome = biome;
    }

    /**
     * Sets the building present in the cell.
     * @param building the building to place in the cell
     */
    public void setBuilding(Building building) {
        this.building = building;
    }

    /**
     * Checks if the cell (field) is empty (i.e., has no building).
     * @return true if the cell has no building, false otherwise
     */
    public Boolean fieldIsEmpty() {
        return this.building == null;
    }

    /**
     * Returns a string representation of the cell.
     * The format is "biome_name" or "biome_name, building_name" if a building is present.
     * @return a string representation of the cell
     */
    public String toString() {
        String str = "";
        if (this.biome != null) {
            str += this.getBiome();
            if (this.building != null) {
                str += ", " + this.getBuilding();
            }
        }
        return str;
    }
    
    public String display() {
        String str = "";
        if (this.biome == null) {
        	str += "  ";
        } else {
            str = this.getBiome().getBgColor() ;
            if (this.building != null) {
                str += this.getBuilding().getPlayer().getColor();
                str += this.getBuilding().getPlayer().getName().charAt(0)+ " "; //building symbol
            } else {
                
            	str += "  ";
            }
            
            str += ConsoleColor.RESET;
        }
        return str;
    }
}