package sudokuSolve;
import assistants.*;
import controller.MenuSudoku;

public class PlayerSolveSudoku 
{
    public static void playerSolveSudoku()  //player solve
    {
        System.out.println("This option can only be accessed if if you have written a file using the first option.");
        System.out.println("If you do have a saved, uncompleted file, enter its name. For example, 'sudoku.txt'. Else, enter 'menu'.");
        String fileName = MenuSudoku.SCANNER.nextLine();
        fileName = fileName.toLowerCase();
        
        int[][] tempGrid= new int[9][9]; //initialises empty 9x9 sudoku grid as a 2D array


        if(fileName.contains("menu"))
            {
                System.out.println("Returning to the main menu...");
                MenuSudoku.mainMenu(); //FIX
            }
        
        FileReadWriteAppend.fileIntoSudokuGrid(fileName, tempGrid, 0, 8); //reads unsolved sudoku

        SudokuSolver sudokuGame = new SudokuSolver();
        tempGrid = sudokuGame.initialiseBoard(tempGrid); //sets up grid as well as a clone of this initial grid

        boolean gameComplete = false;

        while(!gameComplete)
        {
            PrintReadableSudoku.print2DArray(tempGrid);

            System.out.println("Please enter the row number: ");
            int rowNumSolveTime = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            rowNumSolveTime = GeneralisedExceptionHandling.outOfBoundsCheck((rowNumSolveTime-1), false);

            System.out.println("Please enter the column number: ");
            int columnNumSolveTime = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            columnNumSolveTime = GeneralisedExceptionHandling.outOfBoundsCheck((columnNumSolveTime-1), false);

            System.out.println("\nWhat number would you like to replace it with?");
            int newNumSolveTime = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            newNumSolveTime = GeneralisedExceptionHandling.outOfBoundsCheck((newNumSolveTime), false);

            if(sudokuGame.makeMove(rowNumSolveTime, columnNumSolveTime, newNumSolveTime)) //if the move is valid...
            {
                if (sudokuGame.isSolved()) //...check if the sudoku is solved
                {
                    System.out.println("\nCongratulations! You solved the sudoku!");
                    gameComplete = true;
                }
            }
        }
        FileReadWriteAppend.appendFileIntoSudoku(fileName, tempGrid);
    }
}
