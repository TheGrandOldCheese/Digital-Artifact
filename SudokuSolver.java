//put all of the sudoku solving bits into a package

public class SudokuSolver
{
    private int[][] sudokuBoard;
    private boolean[][] initialCells;
    private int gridSize = 9;
    private int box = 3;


    public SudokuSolver()
    {
        sudokuBoard = new int[gridSize][gridSize];
        initialCells = new boolean[gridSize][gridSize];
        initialiseBoard(sudokuBoard); //wouldn't work with tempBoard... be careful
    }

    public void initialiseBoard(int[][] sudokuBoard)
    {
        int[][] initialBoard = sudokuBoard;

        for (int r = 0; r < gridSize; r++)
        {
            for (int c = 0; c < gridSize; c++)
            {
                sudokuBoard[r][c] = initialBoard[r][c];
                initialCells[r][c] = initialBoard[r][c] != 0;
            }
        }
    }
}
