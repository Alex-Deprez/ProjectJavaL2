package util;

import java.util.*;

/**
 * Represents a position in a 2D environment on the x and y axis.
 */
public class Position {
    
    private final int x;
    private final int y;
    
    /** Position constructor
     * @param x position's x coordinates
     * @param y position's y coordinates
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
     * @return true if this.'coordinates' are the same as o.'coordinates', false otherwise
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
    public String representation(){
        return "x: " + this.getX() + "and y: " + this.getY() + ")";
    }
    
    /**
     * Returns a string representation of the position.
     */
    public String toString(){
        return "(" + this.getX() + "," + this.getY() + ")";
    }
    
    public String toLetters() {
    	List<String> lc = ConvertCoordinates.toLetters(this.getX(), this.getY());
    	return "(" + lc.get(0) + "," + lc.get(1) + ")";
    }

}