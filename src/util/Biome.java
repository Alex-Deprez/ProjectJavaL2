package util;

public enum Biome {
    FOREST(Resource.WOOD),        
    MOUNTAIN(Resource.ORE),          
    PASTURE(Resource.SHEEP),      
    FIELD(Resource.WHEAT), 
    SEA(Resource.NONE);       
      
    private Resource resource;

    Biome(Resource resource) {
        this.resource = resource;
    }

    public Resource getResource() {
        return this.resource;
    }

    
}
