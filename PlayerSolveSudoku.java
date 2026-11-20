import java.util.Scanner;

public class PlayerSolveSudoku 
{
    public static void playerSolveSudoku(Scanner scanner)  //player solve
    {
        System.out.println("This option can only be accessed if if you have written a file using the first option.");
        System.out.println("If you do have a saved, uncompleted file, enter its name. For example, 'sudoku.txt'. Else, enter 'menu'.");
        String fileName = scanner.nextLine();
        fileName = fileName.toLowerCase();
        
        int[][] tempBoard = new int[9][9];


        if(fileName.contains("menu"))
            {
                System.out.println("Returning to the main menu...");
                MenuSudoku.mainMenu(scanner); 
            }
        
        SudokuFileReadandWrite.fileIntoSudokuGrid(fileName, tempBoard);

        SudokuSolver sudokuGame = new SudokuSolver();
        //System.out.println(tempBoard);
        tempBoard = sudokuGame.initialiseBoard(tempBoard);

        boolean complete = false;

        while(!complete)
        {
            //how can I refer to sudokBoard here??
            PrintReadableSudoku.print2DArray(tempBoard);

            System.out.println("Please enter row number: ");
            int rowNumSolveTime = GeneralisedExceptionHandling.inputMismatchExceptionCheck(scanner);
            GeneralisedExceptionHandling.outOfBoundsCheck(rowNumSolveTime, scanner);

            System.out.println("Please enter column number: ");
            int columnNumSolveTime = GeneralisedExceptionHandling.inputMismatchExceptionCheck(scanner);
            GeneralisedExceptionHandling.outOfBoundsCheck(columnNumSolveTime, scanner);

            //System.out.println("\nWhat number would you like to replace " + sudokuGame.sudokuBoard[columnNumSolveTime][rowNumSolveTime] + " with?");
            System.out.println("\nWhat number would you like to replace it with?");
            int newNumSolveTime = GeneralisedExceptionHandling.inputMismatchExceptionCheck(scanner);
            GeneralisedExceptionHandling.outOfBoundsCheck(newNumSolveTime, scanner);

            if(sudokuGame.makeMove(rowNumSolveTime, columnNumSolveTime, newNumSolveTime))
            {
                if (sudokuGame.isSolved())
                {
                    //print sudoku out
                    System.out.println("\nCongratulations! You solved the sudoku!");
                    complete = true;
                }
            }
        }
    }
}

