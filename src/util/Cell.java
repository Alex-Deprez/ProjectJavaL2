package util;
import gameUtil.biome.*;
import gameUtil.buildings.*;

/////
public class Cell {
    
    private Building building;
    private Biome biome;

    /////
    public Cell() {
        this(null);
    }

    /////
    public Cell(Biome biome) {
        this.biome = biome;
        this.building = null;
    }


    /////
    public Biome getBiome() {
        return this.biome;
    }

    /////
    public Building getBuilding() {
        return this.building;
    }

    /////
    public void setBiome(Biome biome) {
        this.biome = biome;
    }

    /////
    public void setBuilding(Building building) {
        this.building = building;
    }



    /////
    public Boolean fieldIsEmpty() {
        return this.building == null;
    }



    /////
    public String toString(){
        String str = "";
        if(this.biome != null){
            str += this.getBiome();
            if(this.building != null){
                str += ", " + this.getBuilding();
            }
        }
        return str;
    }
}