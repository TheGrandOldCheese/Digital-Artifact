//put all of the sudoku solving bits into a package
//sudoku board or grid- formalise later with better variable names
//ADD AN UPDATE IF PLAYER WISHES TO SWAP VALUES
public class SudokuSolver
{
    private int[][] sudokuBoard;
    private boolean[][] initialCells;
    private int gridSize = 9;
    private int boxSize = 3;

    public SudokuSolver()
    {
        sudokuBoard = new int[gridSize][gridSize];
        initialCells = new boolean[gridSize][gridSize];
    }

    public int[][] initialiseBoard(int[][] tempBoard)
    {
        for (int r = 0; r < gridSize; r++)
        {
            for (int c = 0; c < gridSize; c++)
            {
                sudokuBoard[r][c] = tempBoard[r][c];
                initialCells[r][c] = tempBoard[r][c] != 0;
            }
        }
        return sudokuBoard;
    }

    public boolean makeMove(int row, int col, int number)
    {
        if (initialCells[row][col])
        {
            System.out.println("You cannot alter an initial cell.");
            return false;
        }
        if (valid(row, col, number))
        {
            sudokuBoard[row][col] = number;
            return true;
        } else
        {
            System.out.println("Invalid move. That number already exists in the row, column or box.");
            return false;
        }
    }

    private boolean valid(int row, int col, int number)
    {
        return validInRow(row, number) && validInCol(col, number) && validInBox(row, col, number);
    }

    private boolean validInRow(int row, int number) //if the same number appears in the row already, returns false
    {
        for (int c = 0; c < gridSize; c++)
        {
            if(sudokuBoard[row][c] == number)
            {
                return false;
            }
        }
        return true;
    }

    private boolean validInCol(int col, int number)
    {
        for (int r = 0; r < gridSize; r++)
        {
            if(sudokuBoard[r][col] == number)
            {
                return false;
            }
        }
        return true;
    }

    private boolean validInBox(int row, int col, int number) //see how I have partitioned my sudoku grid into 3x3 boxes
    {
        int boxRowStart = row - (row % boxSize);
        int boxColStart = col - (col % boxSize);

        for (int r = 0; r < boxSize; r++)
        {
            for (int c = 0; c < boxSize; c++)
            {
                if(sudokuBoard[boxRowStart + r][boxColStart + c] == number)
                {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isSolved()
    {
        for (int r = 0; r < gridSize; r++)
        {
            for (int c = 0; c < gridSize; c++)
            {
                if (sudokuBoard[r][c] == 0)
                {
                    return false;
                }

                int tempNum = sudokuBoard[r][c];
                sudokuBoard[r][c] = 0;
                if (!valid(r, c, tempNum))
                {
                    sudokuBoard[r][c] = tempNum;
                    return false;
                }
                sudokuBoard[r][c] = tempNum;
            }
        }
        return true;
    }
}
