package util;

/**
 * Represents a position in a 2D environment on the x and y axis.
 */
public class Position {
    
    private int x;
    private int y;
    
    /** Position constructor
     * @param int x, position's x coordinates
     * @param int y, position's y coordinates
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }



    /** get the x coordinate
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /** get the y coordinate
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }



    /** equals (proprietary)
     * @return <true> if this.'coordinates' are the same as o.'coordinates', <false> otherwise
     */
    public boolean equals(Object o) {
        if (!(o instanceof Position)){
            return false;
        }
        Position other = (Position) o;
        return (this.x == other.x) && (this.y == other.y);
    }
    
    /**
     * Returns a string representation of the position.
     */
    public String toString(){
        return "x: "+this.getX()+" y: "+this.getY();
    }

}