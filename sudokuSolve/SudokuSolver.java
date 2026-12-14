package sudokuSolve;
import controller.MenuSudoku;

public class SudokuSolver
{
    private int[][] _sudokuGrid;
    private boolean[][] _initialCells;
    public final int gridSize = 9;
    public final int boxSize = 3;

    public SudokuSolver()
    {
        _sudokuGrid = new int[gridSize][gridSize];
        _initialCells = new boolean[gridSize][gridSize];
    }

    public int[][] initialiseBoard(int[][] tempGrid)
    {
        for (int r = 0; r < gridSize; r++)
        {
            for (int c = 0; c < gridSize; c++)
            {
                _sudokuGrid[r][c] = tempGrid[r][c]; //sets up sudoku grid
                _initialCells[r][c] = tempGrid[r][c] != 0; //sets up clone of original grid, to avoid user overwriting original cells
            }
        }
        return _sudokuGrid;
    }

    public boolean makeMove(int row, int col, int number)
    {
        if (_initialCells[row][col])
        {
            System.out.println("You cannot alter an initial cell.");
            return false;
        }
        if (valid(row, col, number, false))
        {
            _sudokuGrid[row][col] = number;
            return true;
        } else
        {
            return false;
        }
    }

    private boolean valid(int row, int col, int number, boolean isTestOccurring)
    {
        return validInRow(row, number, isTestOccurring) && validInCol(col, number, isTestOccurring) && validInBox(row, col, number, isTestOccurring);
    }

    public boolean validInRow(int row, int number, boolean isTestOccurring) //if the same number appears in the same row, returns false
    {
        for (int c = 0; c < gridSize; c++)
        {
            if(_sudokuGrid[row][c] == number)
            {
                if (isTestOccurring)
                {
                    return false;
                }
                swapMove(row, c, number);
                return false;
            }
        }
        return true;
    }

    public boolean validInCol(int col, int number, boolean isTestOccurring) //if the same number appears in the same column, returns false
    {
        for (int r = 0; r < gridSize; r++)
        {
            if(_sudokuGrid[r][col] == number)
            {
                if (isTestOccurring)
                {
                    return false;
                }
                swapMove(r, col, number);
                return false;
            }
        }
        return true;
    }

    public boolean validInBox(int row, int col, int number, boolean isTestOccurring) //if the same number appears in the same 3x3 box, returns false
    {
        int boxRowStart = row - (row % boxSize);
        int boxColStart = col - (col % boxSize);

        for (int r = 0; r < boxSize; r++)
        {
            for (int c = 0; c < boxSize; c++)
            {
                if(_sudokuGrid[boxRowStart + r][boxColStart + c] == number)
                {
                    if (isTestOccurring)
                    {
                        return false;
                    }
                    swapMove((boxRowStart+r), (boxColStart+c), number);
                    return false;
                }
            }
        }
        return true;
    }

    public void swapMove(int rowOfNumToSwap, int colOfNumToSwap, int number)
    {
        System.out.println(number + " already exists within the coordinates [" + (rowOfNumToSwap + 1) + "][" + (colOfNumToSwap + 1) + "].");
        System.out.println("Would you like to abandon the move, or change the original coordinate's value to zero?");
        String abandonMoveOrChangeToZero = "";

        while (true)
        {
            abandonMoveOrChangeToZero = MenuSudoku.SCANNER.nextLine().toLowerCase();

            if(abandonMoveOrChangeToZero.contains("abandon"))
            {
                break;
            }
            else if(abandonMoveOrChangeToZero.contains("zero"))
            {
                if(_initialCells[rowOfNumToSwap][colOfNumToSwap])
                {
                    System.out.println("The original coorindate is an initial number. You cannot alter an initial cell.");
                    break;
                }
                else
                {
                    System.out.println("The original number has been set to zero.");
                    _sudokuGrid[rowOfNumToSwap][colOfNumToSwap] = 0;
                    break;
                }
            }
        }
    }

    public boolean isSolved()
    {
        for (int r = 0; r < gridSize; r++)
        {
            for (int c = 0; c < gridSize; c++)
            {
                if (_sudokuGrid[r][c] == 0) //if there is a zero in the grid, the sudoku is not solved
                {
                    return false;
                }

                int tempNum = _sudokuGrid[r][c];
                _sudokuGrid[r][c] = 0;
                if (!valid(r, c, tempNum, false))
                {
                    _sudokuGrid[r][c] = tempNum;
                    return false;
                }
                _sudokuGrid[r][c] = tempNum;
            }
        }
        return true;
    }
}
