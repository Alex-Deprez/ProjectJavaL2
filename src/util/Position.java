package util ; 
public class Position{
    // attribut de la classe :
    private int x;
    private int y;

    // Constructeur :
    public Position(int x,int y){
        this.x = x;
        this.y = y;
    }

    /**
     * retrun the value of abcices 
     * @return absices
     */
    public int getX(){
        return this.x;
    }

    /**
     * retrun the value of ordonate 
     * @return ordonate
     */
    public int getY(){
        return this.y;
    }


    
    /**
     * return the equality on two object 
     * @return if the position are similar than an other 
     */
    public boolean equals(Object o ){
        if(!(o instanceof Position)){
            return false;
        }
        Position other = (Position) o;
        boolean sameX = this.getX() == other.getX();
        boolean sameY = this.getY() == other.getY();
        return sameX && sameY;
    }

    public String toString(){
        return "x: "+this.getX()+" y: "+this.getY();
    }

}
