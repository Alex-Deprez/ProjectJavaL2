package util;

/**
 * Represents an entity in the game.
 * Each entity is has a name.
 */
public abstract class Entity {

	private String name;
	
	/**
     * Constructs an entity with the specified name.
     * @param name	the name of the entity
     */
	protected Entity(String name){
		this.name = name;
	}
	
	/**
     * Retrieves the name of the building.
     * @return the name of the building
     */
	public String getName() {
		return this.name;
	}
	
	@Override
    public boolean equals(Object obj) {
        if ((obj == null) || !(obj instanceof Entity) || (!obj.getClass().getName().equals(this.getClass().getName())) )
        	return false;
        Entity other = (Entity) obj;
        return this.getName().equals(other.getName());
    }
	public String toString(){
		return this.getName();
	}
}
