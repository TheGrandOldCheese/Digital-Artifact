import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//CHANGE NAME

class outOfBounds extends Exception  //custom exception
{
    public outOfBounds(String errorMessage)
    {
        super(errorMessage);  
    }
}

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
      
public class DigitalArtefact1
{
    public static void main(String[] args)
    {
        //this section acts as an introduction to the code

        System.out.println("Hello and welcome to the programme.");
        Scanner scanner = new Scanner(System.in);

        System.out.println("But first, what is your name?");
        String forename = scanner.nextLine();

        System.out.println("Welcome to the programme, " + forename + ".\nNow, let's begin...");
        

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //this section serves to give the user options

        System.out.println("In this programme, you have four choices:\nOption 1: Input a sudoku\nOption 2: Let the computer solve the sudoku\nOption 3: View solved sudokus\nOption 4: Solve the sudoku yourself");
        int option = 0;
        String proceed = "yes";
        
        while(proceed.equals("yes"))
        {
            do
            {
                System.out.println("Please select the options, from 1 to 4.");
                try
                {
                    option = scanner.nextInt();
                }
                catch(Exception e) 
                {
                    System.out.println("Please enter a number between 1 and 4."); //exceptions are caught here
                }

                scanner.nextLine();
            }
            while(!((option == 1) || (option == 2) || (option == 3) || (option == 4)));

            System.out.println("Thank you, " + forename + ". You have selected option number " + option + ".\n");
        
            switch(option)
            {
                case 1:
                    optionOne(scanner); //sudoku input
                    break;
            
                case 2:
                    optionTwo(); //computer solve sudoku
                    break;
            
                case 3:
                    optionThree(); //person solve sudoku
                    break;

                default:
                    optionFour(); //you solve sudoku
            }

            System.out.println("Do you want to proceed?");
            proceed = scanner.nextLine();
            proceed = proceed.toLowerCase();
        }

        System.out.println("The programme will exit now. Goodbye!");
        scanner.close();
    }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void optionOne(Scanner scanner)  //won't be able to take inputs without 'scanner' parameter
    {
        System.out.println("The sudoku comes in this format...\n");  
        
        //this grid will be moved elsewhere
        int[][] sudokuGrid;
        sudokuGrid = new int[9][9];
        
        print2DArray(sudokuGrid);
        System.out.println("\n...where '0' is a placeholder.\n");

        //TEST THIS METHOD USING A NON-UNIQUE GRID
        int columnNum = -1;  //below loop will continue until the user inputs -1
        int rowNum = -1;  //below loop will continue until the user inputs -1
        String proceedOptionOne = "";

        System.out.println("Please enter a row and column number to replace with a number between '1' and '9' inclusive.\nInput '-1' at any point to end the loop. ");

        while(!(proceedOptionOne.equals("no"))) 
        {   try
            {
                System.out.println("Column: ");
                columnNum = scanner.nextInt();
                System.out.println("Row: ");
                rowNum = scanner.nextInt(); 
                scanner.nextLine();

                if ((columnNum>8) || (columnNum<-1) || (rowNum>8) || (rowNum<-1))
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
            scanner.nextLine(); //how to get rid of gap???
             

            System.out.println("Please see the current board:\n");
            print2DArray(sudokuGrid);

            System.out.println("\nDo you want to continue with option one?");
            proceedOptionOne = scanner.nextLine();
            proceedOptionOne = proceedOptionOne.toLowerCase();
        }
        
        scanner.nextLine();  //ensures that the code does not immediately close after finishing this option
        
        System.out.println("\nWhat would you like to call this sudoku?"); //

        String sudokuName = scanner.nextLine();

        StringBuilder builder = new StringBuilder(); //is there a way to combine this with print2DArray?
        {
            for (int i = 0; i < sudokuGrid.length; i++) //row
        {
            if ((i % 3 == 0) && (i != 0))
                {
                    builder.append("---------------------\n");  
                }
                for (int j = 0; j < sudokuGrid[i].length; j++) //column
                {   
                    if ((j % 3 == 0) && (j != 0))
                        {
                            builder.append("| ");  
                        }   
                        builder.append(sudokuGrid[i][j] + " ");
                }
                builder.append("\n");
            }
            try
            {
                BufferedWriter writer = new BufferedWriter(new FileWriter(sudokuName + ".txt"));
                writer.write(builder.toString());  //saves the string representation of the board
                writer.close();
                System.out.println("\nThe file " + sudokuName + ".txt has been saved. Happy puzzling!");
            }
            catch(IOException e)
            {
                System.out.println("Error writing file.");
            }
        }   
    }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void optionTwo()
    {
        System.out.println("Searching for a sudoku grid...");  
    }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void optionThree()
    {
        System.out.println("c");  
    }

    private static void optionFour()
    {
        System.out.println("c");  
    }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void print2DArray(int[][] grid)  //prints the sudoku in a readable format
    {
        /* formatting the sudoku board into several 3x3 grids
            helps with solving the board */

        for (int i = 0; i < grid.length; i++) //rows
        {  
            if ((i % 3 == 0) && (i != 0))
            {
                System.out.println("---------------------");  
            }
            for (int j = 0; j < grid[i].length; j++) //columns
            {   
                if ((j % 3 == 0) && (j != 0))
                {
                    System.out.print("| ");  
                }
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}
}
