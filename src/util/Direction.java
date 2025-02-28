package util;


/**
 * Defines 8 vector (2D, x and y axis) in order to move on a board/grid.
 */
public enum Direction {
    
	/** North */
    N(0,-1),
    
    /** South */
    S(0,1),
    
    /** East */
    E(1,0),
    
    /** West */
    W(-1,0),
    
    /** North West */
    NW(-1,-1),
    
    /** South West */
    SW(-1,1),
    
	/** North East */
    NE(1,-1),
    
    /** South East */
    SE(1,1);
    
    private final int deltaX;
    private final int deltaY;
    
    /** Direction constructor
     * @param int deltaX, x vector's coordinate
     * @param int deltaY, y vector's coordinate
     */
    Direction(int deltaX, int deltaY) {
        this.deltaX = deltaX;
        this.deltaY = deltaY;
    }



    /** get delta x
     * @return this vector x coordinate
     */
    public int getDeltaX() {
        return deltaX;
    }

    /** get delta y
     * @return this vector y coordinate
     */
    public int getDeltaY() {
        return deltaY;
    }
}