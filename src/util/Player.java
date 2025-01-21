package util;

/////
public abstract class Player {
    
    private String name;
    //private Color color;
    
    /** constructor (parameterized)
     * @param String name, player's name
     * --@param Color color, player's color
     */
    public Player(String name/*, Color color*/) {
        this.name = name;
        //this.color = color;
    }



    /** get player's name
     * @return player's name
     */
    public String getName() {
        return this.name;
    }

    /** get player's color
     * @return player's color
     */
    /*public Color getColor() {
        return this.color;
    }*/
    
    /** get the first letter of player's name
     * @return first letter of player's name
     */
    public String firstLetterName() {
        return ("" + this.getName().charAt(0)).toUpperCase();
    }
}