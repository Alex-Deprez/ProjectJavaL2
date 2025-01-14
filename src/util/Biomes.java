package util;

public enum Biomes {
    FOREST(Resources.WOOD),        
    MOUNTAIN(Resources.ORE),          
    PASTURE(Resources.SHEEP),      
    FIELD(Resources.WHEAT), 
    SEA(null);       
      
    private final Resources resource;

    Biomes(Resources resource) {
        this.resource = resource;
       
    }

    public Resources getResource() {
        return resource;
    }

    
}
