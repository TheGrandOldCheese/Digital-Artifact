//put all of the sudoku solving bits into a package
//sudoku board or grid- formalise later with better variable names
//ADD AN UPDATE IF PLAYER WISHES TO SWAP VALUES
public class SudokuSolver
{
    private int[][] _sudokuBoard;
    private boolean[][] _initialCells;
    private final int _gridSize = 9;
    private final int _boxSize = 3;

    public SudokuSolver()
    {
        _sudokuBoard = new int[_gridSize][_gridSize];
        _initialCells = new boolean[_gridSize][_gridSize];
    }

    public int[][] initialiseBoard(int[][] tempBoard)
    {
        for (int r = 0; r < _gridSize; r++)
        {
            for (int c = 0; c < _gridSize; c++)
            {
                _sudokuBoard[r][c] = tempBoard[r][c];
                _initialCells[r][c] = tempBoard[r][c] != 0;
            }
        }
        return _sudokuBoard;
    }

    public boolean makeMove(int row, int col, int number)
    {
        if (_initialCells[row][col])
        {
            System.out.println("You cannot alter an initial cell.");
            return false;
        }
        if (valid(row, col, number))
        {
            _sudokuBoard[row][col] = number;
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
        for (int c = 0; c < _gridSize; c++)
        {
            if(_sudokuBoard[row][c] == number)
            {
                return false;
            }
        }
        return true;
    }

    private boolean validInCol(int col, int number)
    {
        for (int r = 0; r < _gridSize; r++)
        {
            if(_sudokuBoard[r][col] == number)
            {
                return false;
            }
        }
        return true;
    }


    private boolean validInBox(int row, int col, int number) //see how I have partitioned my sudoku grid into 3x3 boxes
    {
        int boxRowStart = row - (row % _boxSize);
        int boxColStart = col - (col % _boxSize);

        for (int r = 0; r < _boxSize; r++)
        {
            for (int c = 0; c < _boxSize; c++)
            {
                if(_sudokuBoard[boxRowStart + r][boxColStart + c] == number)
                {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isSolved()
    {
        for (int r = 0; r < _gridSize; r++)
        {
            for (int c = 0; c < _gridSize; c++)
            {
                if (_sudokuBoard[r][c] == 0)
                {
                    return false;
                }

                int tempNum = _sudokuBoard[r][c];
                _sudokuBoard[r][c] = 0;
                if (!valid(r, c, tempNum))
                {
                    _sudokuBoard[r][c] = tempNum;
                    return false;
                }
                _sudokuBoard[r][c] = tempNum;
            }
        }
        return true;
    }
}
