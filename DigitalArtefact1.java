import java.util.Scanner;

//this code is an approximate plan, and may not be kept to.
//CHANGE NAME, CLOSE SCANNER

class outOfBounds extends Exception  //borrows features from Exception
{
    public outOfBounds(String errorMessage)
    {
        super(errorMessage);  
    }
}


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

    private static void optionOne(Scanner scanner) //won't be able to take inputs without 'scanner' parameter
    {
        System.out.println("The sudoku comes in this format...\n");  
        
        //this grid will be moved elsewhere
        int[][] empty_grid = {
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0, 0 } 
        };

        print2DArray(empty_grid);
        System.out.println("\n...where '0' is a placeholder.\n");

        //TEST THIS METHOD USING A NON-UNIQUE GRID
        int columnNum = -1;  //below loop will continue until the user inputs -1
        int rowNum = -1;  //below loop will continue until the user inputs -1

        System.out.println("Please enter a row and column number to replace with a number between '1' and '9' inclusive.\nInput '-1' at any point to end the loop. ");

        do 
        {   try
            {
                System.out.println("Column: ");
                columnNum = scanner.nextInt();
                System.out.println("Row: ");
                rowNum = scanner.nextInt(); 

                if ((columnNum>9) || (columnNum<0) || (rowNum>9) || (rowNum<0))
                    throw new outOfBounds("Please enter a row and column number to replace with a number between '1' and '9' inclusive.");
            }
            catch(outOfBounds e) //this catches any numbers outside of 1 and 9, custom exception
            {
                System.out.println("Error: " + e);
                scanner.nextLine();
            }
            catch (Exception e) //this catches the wrong inputs such as a character
            {
                System.out.println("Error: inputMismatchException. Please enter a row and column number to replace with a number between '1' and '9' inclusive.");
                scanner.nextLine();  //without this, there would be an infinite loop of the catch and 'Column:'
            }
        }while((columnNum!=-1) && (rowNum!=-1));
        
        scanner.nextLine(); //ensures that the code does not immediately close after finishing this option
    }

    private static void optionTwo()
    {
        System.out.println("b");  
    }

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

        for (int i = 0; i < grid.length; i++)
        {  
            if ((i % 3 == 0) && (i != 0))
            {
                System.out.println("---------------------");  
            }
            for (int j = 0; j < grid[i].length; j++)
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
