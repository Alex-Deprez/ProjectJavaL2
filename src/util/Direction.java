package util;

/////
public enum Direction {
    
    N(0,-1), S(0,1), W(-1,0), E(1,0);
    
    private final int deltaX;
    private final int deltaY;
    
    /** constructor (parameterized)
     * @param int deltaX, x vector's coordinate (column in the game)
     * @param int deltaY, y vector's coordinate (row in the game)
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