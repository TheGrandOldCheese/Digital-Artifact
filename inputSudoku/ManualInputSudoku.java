package inputSudoku;
import assistants.*;
import controller.MenuSudoku;

public class ManualInputSudoku 
{
    
    public static void inputSudoku()
    {
        System.out.println("The sudoku comes in this format...\n");  
        
        int[][] sudokuGrid; 
        sudokuGrid = new int[9][9]; //initialises empty 9x9 sudoku grid as a 2D array
        
        PrintReadableSudoku.print2DArray(sudokuGrid);
        System.out.println("\n...where '0' is a placeholder.\n");

        int columnNum = 0;
        int rowNum = 0; 
        String proceedInputSudoku = ""; //determines whether user wants to continue inputting values in the sudoku

        System.out.println("Please enter a row and column number to replace with a number between '1' and '9' inclusive.");
        System.out.println("For example, the coordinate in the top left corner is [1][1].");
        while(!(proceedInputSudoku.equals("no"))) 
        {
            System.out.println("Column: ");
            columnNum = GeneralisedExceptionHandling.inputMismatchExceptionCheck(); //is the number an integer?
            columnNum = GeneralisedExceptionHandling.outOfBoundsCheck((columnNum-1), false); //is the number between 1 and 9 inclusive?
            
            System.out.println("Row: "); 
            rowNum = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            rowNum = GeneralisedExceptionHandling.outOfBoundsCheck((rowNum-1), false);


            //once the inputs pass the exception handling, it is time to swap out the '0's with the number the user wants to insert
            System.out.println("\nWhat number would you like to replace " + sudokuGrid[columnNum][rowNum] + " with?");
            int numToInsertInGrid = 0;

            numToInsertInGrid = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            numToInsertInGrid = GeneralisedExceptionHandling.outOfBoundsCheck(numToInsertInGrid,false);

            sudokuGrid[rowNum][columnNum] = numToInsertInGrid; //puts the number the user wants to insert in the user's chosen coordinate

            System.out.println("Thank you. The switch has been made.\n");
             

            System.out.println("Please see the current board:\n");
            PrintReadableSudoku.print2DArray(sudokuGrid); 

            System.out.println("\nDo you want to continue with option one?");
            proceedInputSudoku = MenuSudoku.SCANNER.next().toLowerCase(); //gap should be fixed
        }
        
        MenuSudoku.SCANNER.nextLine();  //ensures that the code does not immediately close after finishing this option
        

        System.out.println("\nWhat would you like to call this sudoku?"); //

        String sudokuName = MenuSudoku.SCANNER.nextLine();
        FileReadWriteAppend.writeSudokuIntoFile(sudokuGrid, sudokuName);
    }
}

//Why a 2D array?
//I can use it to store rows and columns easier