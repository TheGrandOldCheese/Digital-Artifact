import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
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
                    optionTwo(scanner); //computer solve sudoku
                    break;
            
                case 3:
                    optionThree(); //person solve sudoku
                    break;

                default:
                    optionFour(); //you solve sudoku
            }

            System.out.println("Do you want to proceed with the programme?");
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
        
        int[][] sudokuGrid;
        sudokuGrid = new int[9][9];
        
        print2DArray(sudokuGrid);
        System.out.println("\n...where '0' is a placeholder.\n");

        //TEST THIS METHOD USING A NON-UNIQUE GRID
        int columnNum = -1;  //below loop will continue until the user inputs -1
        int rowNum = -1;  //below loop will continue until the user inputs -1
        String proceedOptionOne = "";

        System.out.println("Please enter a row and column number to replace with a number between '1' and '9' inclusive.");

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

        StringBuilder builder = new StringBuilder(); 
        for(int i = 0; i < sudokuGrid.length; i++)  //row
            {
                for(int j = 0; j < sudokuGrid.length; j++) //column
                    {
                        builder.append(sudokuGrid[i][j]+""); //appends to the output string...
                        if(j < sudokuGrid.length - 1) //...if it isn't the last row element
                            builder.append(",");  //separates numbers by commas (useful for reading file in option 2)
                    }
                    builder.append("\n"); //new line
            }
            try
            {
                BufferedWriter writer = new BufferedWriter(new FileWriter(sudokuName + ".txt"));
                writer.write(builder.toString());  //saves the string representation of the board
                writer.close();
                System.out.println("\nThe file " + sudokuName + ".txt has been saved. Happy puzzling!\nReturning to the main menu...");
            }
            catch(IOException e)
            {
                System.out.println("Error writing file.");
            }
        }   
    

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void optionTwo(Scanner scanner)  //computer solve
    {
        System.out.println("This option can only be accessed if if you have written a file using the first option.");
        System.out.println("If you do have a saved, uncompleted file, enter its name. For example, 'sudoku.txt'. Else, enter 'menu'.");
        String fileName = scanner.nextLine();
        fileName = fileName.toLowerCase();
        
        int[][] tempBoard = new int[9][9];


        if(fileName.contains("menu"))
            {
                System.out.println("Returning to the main menu...");
                return;   
            }
        
        else
            {
                fileIntoSudokuGrid(fileName, tempBoard);
                /*is there a better way of returning to main 
                    if an error is caught?*/
            }

            
        int[][] empty = new int[9][9]; //initialise empty 2D array
        boolean emptyCheck = Arrays.deepEquals(empty, tempBoard); //if tempBoard is 'empty' (doesn't exist in the files)...
        if (emptyCheck == true)
        {
            return;  //...the code will return to main
        }

    }
    
//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void optionThree()  //view solved
    {
        System.out.println("c");  
    }

    private static void optionFour()  //player solve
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

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static int[][] fileIntoSudokuGrid(String fileName, int[][] tempBoard)
    {
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName)))
        {
            String line = "";
            int row = 0;
            while((line = reader.readLine()) != null)
            {
                String[] cols = line.split(","); //puts file into a long, single list
                int column = 0;
                for(String c: cols)
                {
                    tempBoard[row][column] = Integer.parseInt(c); //converts String to primitive int
                    column++;
                }
                row++;
            }
            reader.close(); 
        }
        catch (IOException e)
        {
            System.out.println("Error reading file.");
        }
        return tempBoard;
    }
}
