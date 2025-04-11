package util;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a game board consisting of a 2D grid of cells.
 */
public class Board {

    private final int xAxis;
    private final int yAxis;
    private final Cell[][] grid;

    /**
     * Constructs a Board with the specified dimensions.
     * @param xAxis the width of the board
     * @param yAxis the height of the board
     */
    public Board(int xAxis, int yAxis) {
        this.xAxis = xAxis;
        this.yAxis = yAxis;
        this.grid = new Cell[yAxis][xAxis];
    }

    /**
     * Gets the width of the board.
     * @return the number of columns (x-axis size)
     */
    public int getXAxis() {
        return this.xAxis;
    }

    /**
     * Gets the height of the board.
     * @return the number of rows (y-axis size)
     */
    public int getYAxis() {
        return this.yAxis;
    }

    /**
     * Gets the grid representing the board.
     * @return a 2D array of cells
     */
    public Cell[][] getGrid() {
        return this.grid;
    }

    /**
     * Checks whether the given position is within the grid.
     * @param position the position to check
     * @return {@code true} if the position is within the grid, {@code false} otherwise
     */
    public boolean isInGrid(Position position) {
        int row = position.getY();
        int column = position.getX();
        return 0 <= row && row < this.getYAxis() &&
               0 <= column && column < this.getXAxis();
    }

    /**
     * Checks whether the given position in the grid is empty.
     * @param position the position to check
     * @return {@code true} if the position is empty, {@code false} otherwise
     * @throws InvalidPositionException if the position is out of bounds
     */
    public boolean isEmpty(Position position) throws InvalidPositionException {
        return this.getCellAt(position) == null;
    }

    /**
     * Places a cell at the specified position in the grid.
     * @param position the position in the grid where the cell should be placed
     * @param cell the cell to place
     * @throws InvalidPositionException if the position is out of bounds
     */
    public void putCellAt(Position position, Cell cell) throws InvalidPositionException {
        if (!this.isInGrid(position)) {
            throw new InvalidPositionException("Invalid position to put the cell");
        }
        this.grid[position.getY()][position.getX()] = cell;
    }

    /**
     * Retrieves the cell at the specified position in the grid.
     * @param position the position in the grid from which to retrieve the cell
     * @return the cell at the given position, or {@code null} if no cell exists there
     * @throws InvalidPositionException if the position is out of bounds
     */
    public Cell getCellAt(Position position) throws InvalidPositionException {
        if (!this.isInGrid(position)) {
            throw new InvalidPositionException("Invalid position selected, out of the grid");
        }
        return this.grid[position.getY()][position.getX()];
    }

    /**
     * Gets the neighbours of a position in the grid.
     * @param position the position to get the neighbours of
     * @return a list of neighbouring positions
     */

    public List<Position> getNeighbours(Position position)  {
        List<Position> neighbours = new ArrayList<>();
        int x = position.getX();
        int y = position.getY();
        for (Direction direction : new Direction[]{Direction.E, Direction.W, Direction.N, Direction.S}) {
            Position neighbour = new Position(x + direction.getDeltaX(), y + direction.getDeltaY());
            if (this.isInGrid(neighbour)) {
                neighbours.add(neighbour);
            }
        }
        return neighbours;
    }
    
    //TODO update display with symbols/letter for each building and initial for player
    /**
     * Returns a string representation of the grid.
     * @return a formatted string representation of the board
     */
    public String displayableGrid() {
        try {
            String chain = "  ";

            for (int colNb = 0; colNb < this.xAxis; colNb++) {
                char letter = (colNb < 26) ? ((char) ('A' + colNb)) : ((char) ('a' + (colNb % 26)));
                chain += " " + letter;
            }
            chain += "\n";

            for (int row = 0; row < this.yAxis; row++) {
                char letter = (row < 26) ? ((char) ('A' + row)) : ((char) ('a' + (row % 26)));
                chain += " " + letter;
                for (int col = 0; col < this.xAxis; col++) {
                    Cell cell = this.getCellAt(new Position(col, row));
                    chain += cell.display();
                    //chain += cell.getBiome().getBgColor() + "  " + ConsoleColor.RESET;
                }
                chain += "\n";
            }
            return chain;
        }
        catch (Exception e) {
            System.out.println("Problem occured while displaying grid the gamle need to be restarted");
            System.exit(1);
        }
        return " ";
    }
}