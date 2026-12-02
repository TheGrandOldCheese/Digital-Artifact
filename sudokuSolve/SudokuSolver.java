package sudokuSolve;

import controller.MenuSudoku;
//import testing.ValidatorTest;

//put all of the sudoku solving bits into a package
//sudoku board or grid- formalise later with better variable names
//class with just the validators?

public class SudokuSolver
{
    private int[][] _sudokuBoard;
    private boolean[][] _initialCells;
    public final int gridSize = 9;
    public final int boxSize = 3;

    public SudokuSolver()
    {
        _sudokuBoard = new int[gridSize][gridSize];
        _initialCells = new boolean[gridSize][gridSize];
    }

    public int[][] initialiseBoard(int[][] tempBoard)
    {
        for (int r = 0; r < gridSize; r++)
        {
            for (int c = 0; c < gridSize; c++)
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
            return false;
        }
    }

    private boolean valid(int row, int col, int number)
    {
        return validInRow(row, number) && validInCol(col, number) && validInBox(row, col, number);
    }

    public boolean validInRow(int row, int number) //if the same number appears in the row already, returns false
    {
        for (int c = 0; c < gridSize; c++)
        {
            if(_sudokuBoard[row][c] == number)
            {
                swapMove(row, c, number);
                return false;
            }
        }
        return true;
    }

    public boolean validInCol(int col, int number)
    {
        for (int r = 0; r < gridSize; r++)
        {
            if(_sudokuBoard[r][col] == number)
            {
                swapMove(r, col, number);
                return false;
            }
        }
        return true;
    }

    public boolean validInBox(int row, int col, int number) //see how I have partitioned my sudoku grid into 3x3 boxes
    {
        int boxRowStart = row - (row % boxSize);
        int boxColStart = col - (col % boxSize);

        for (int r = 0; r < boxSize; r++)
        {
            for (int c = 0; c < boxSize; c++)
            {
                if(_sudokuBoard[boxRowStart + r][boxColStart + c] == number)
                {
                    swapMove((boxRowStart+r), (boxColStart+c), number);
                    return false;
                }
            }
        }
        return true;
    }

    public void swapMove(int rowOfNumToSwap, int colOfNumToSwap, int number)
    {
        System.out.println(number + " already exists within the coordinates [" + rowOfNumToSwap + "][" +  colOfNumToSwap + "].");
        System.out.println("Would you like to abandon the move, or change the original coordinate's value to zero?");
        String abandonMoveOrChangeToZero = "";
        //During the test, comment abandonMoveOrChangeToZero, and uncomment abandonMoveOrChangeToZero = "abandon"

        while (true)
        {
            //abandonMoveOrChangeToZero = "abandon";
            abandonMoveOrChangeToZero = MenuSudoku.SCANNER.nextLine().toLowerCase();

            if(abandonMoveOrChangeToZero.contains("abandon"))
            {
                System.out.println("\nAbandoning move...");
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
                    _sudokuBoard[rowOfNumToSwap][colOfNumToSwap] = 0;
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
