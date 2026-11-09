import java.util.Scanner;

public class ManualInputSudoku {
    
    public static void inputSudoku(Scanner scanner)  //won't be able to take inputs without 'scanner' parameter
    {
        System.out.println("The sudoku comes in this format...\n");  
        
        int[][] sudokuGrid;
        sudokuGrid = new int[9][9];
        
        PrintReadableSudoku.print2DArray(sudokuGrid);
        System.out.println("\n...where '0' is a placeholder.\n");

        //TEST THIS METHOD USING A NON-UNIQUE GRID
        int columnNum = -1;  //below loop will continue until the user inputs -1
        int rowNum = -1;  //below loop will continue until the user inputs -1
        String proceedOptionOne = "";

        System.out.println("Please enter a row and column number to replace with a number between '1' and '9' inclusive.");
        //try catch function
        while(!(proceedOptionOne.equals("no"))) 
        {   try
            {
                System.out.println("Column: ");
                columnNum = scanner.nextInt();
                System.out.println("Row: ");
                rowNum = scanner.nextInt(); 
                scanner.nextLine();

                if ((columnNum>8) || (columnNum<0) || (rowNum>8) || (rowNum<0))
                    throw new outOfBounds("please enter two indexes to replace with a number between '1' and '9' inclusive.");
            }
            catch(outOfBounds e) //this catches any numbers outside of 1 and 9
            {
                System.out.println("Error, " + e);
                continue;
            }
            catch(Exception e) //this catches the wrong inputs such as a character
            {
                System.out.println("Error, inputMismatchException: please enter two indexes to replace with a number between '1' and '9' inclusive.");
                scanner.nextLine();  //without this, there would be an infinite loop of the catch and 'Column:'
                continue;
            }

            //once the inputs pass the exception handling, it is time to swap out the '0's with the numbers...
            System.out.println("\nWhat number would you like to replace " + sudokuGrid[columnNum][rowNum] + " with?");
            int newNum = 0;

            try
            {
                newNum = scanner.nextInt();
                if ((newNum<0) || (newNum>9))
                    throw new outOfBounds("please enter a number between '1' and '9'");
            }
            catch(outOfBounds e)
            {
                System.out.println("Error, " + e);
                continue;
            }
            catch(Exception e)
            {
                System.out.println("Error, inputMismatchException: please enter two indexes to replace with a number between '1' and '9' inclusive.");
                scanner.nextLine();
                continue;
            }

            sudokuGrid[rowNum][columnNum] = newNum; 

            System.out.println("Thank you. The switch has been made.\n");
            scanner.nextLine(); 
             

            System.out.println("Please see the current board:\n");
            PrintReadableSudoku.print2DArray(sudokuGrid); 

            System.out.println("\nDo you want to continue with option one?");
            proceedOptionOne = scanner.next(); //gap should be fixed
            proceedOptionOne = proceedOptionOne.toLowerCase();
        }
        
        scanner.nextLine();  //ensures that the code does not immediately close after finishing this option
        

        System.out.println("\nWhat would you like to call this sudoku?"); //

        String sudokuName = scanner.nextLine();
        SudokuFileReadandWrite.writeSudokuIntoFile(sudokuGrid, sudokuName);
    }
}
