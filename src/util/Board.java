package util;


// IMPORTS packages
//import pack1.*;



/** class description */
public class Board {
    
    // ATTRIBUTES
    private int xAxis;
    private int yAxis;
    private Cell[][] grid;
    


    /** constructor (parameterized)
     * @param int xAxis, x axis size
     * @param int yAxis, y axis size
     */
    public Board(int xAxis, int yAxis) {
        this.xAxis = xAxis;
        this.yAxis = yAxis;
        this.grid = new Cell[yAxis][xAxis];
    }

    public int getXAxis(){
        return this.xAxis;
    }

    public int getYAxis(){
        return this.yAxis;
    }

    public Cell[][] getGrid(){
        return this.grid;
    }



    /** whether or not the position is in the grid
     * @return <code>true</code> if the position is valid else <code>false</code>
     */
    public boolean isInGrid(Position position) {
        int row = position.getY();
        int column = position.getX();
        return 0 <= row && row < this.getYAxis() &&
            0 <= column && column < this.getXAxis();
    }

    /** whether or not this position in the grid is empty
     * @param Position position, the position which we'd like to check
     * @return whether or not it is empty
     */
    public boolean isEmpty(Position position) throws InvalidPositionException {
      if (! this.isInGrid(position)) {
            throw new InvalidPositionException("Invalid position to put the cell");
        }  
		return this.getCellAt(position) == null;
    }



    /** puts a cell at the desired position
     * @param Position position, the position in the grid where to put the cell
     * @param Cell cell, the cell
     * @throws InvalidPositionException if the position is out of the grid
     */
    public void putCellAt(Position position, Cell cell) throws InvalidPositionException {
        if (! this.isInGrid(position)) {
            throw new InvalidPositionException("Invalid position to put the cell");
        }
        this.grid[position.getY()][position.getX()] = cell;
    }

    /** gets the cell at the desired position
     * @param Position position, a position in the grid from which we'd like to get the cell
     * @return the cell at this position, `null` if there isn't one
     * @throws InvalidPositionException if the position is out of the grid
     */
    public Cell getCellAt(Position position) throws InvalidPositionException {
        if (! this.isInGrid(position)) {
            throw new InvalidPositionException("Invalid position selected, out of the grid");
        }
        return this.grid[position.getY()][position.getX()];
    }



    /** returns a representation of the grid (proprietary)
     * @return the grid representation
     */
    public String displayableGrid() {
        String chain = " ";

        for (int colNb = 0; colNb < this.xAxis; colNb++){
            chain += " " + colNb;
        }
        chain += "\n";
        for (int row = 0; row < this.yAxis; row++){
            chain += row;
            for (int col = 0; col < this.xAxis; col++){
                switch(this.grid[row][col].getBiome()){
					 case SEA: chain += " " +"~"; break;
					 case MOUNTAIN: chain += " " +"M";break;
					 case PASTURAGE: chain += " " +"P";break;
					 case FOREST: chain += " " +"#";break;
					 case AGR_FIELD: chain += " " +"F";break;
					 }
            }
            chain += "\n";
        }
        return chain;
    }
}
