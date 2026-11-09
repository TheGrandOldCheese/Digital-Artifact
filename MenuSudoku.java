import java.util.Scanner;

public class MenuSudoku 
{
    public static void mainMenu()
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
                    ManualInputSudoku.inputSudoku(scanner); 
                    break;
            
                case 2:
                    ComputerSolveSudoku.computerSolveSudoku(scanner); 
                    break;
            
                //case 3:
                    //viewSudoku(); 
                    //break;

                //default:
                    //playerSolveSudoku();
            }

            System.out.println("Do you want to proceed with the programme?");
            proceed = scanner.nextLine();
            proceed = proceed.toLowerCase();
        }

        System.out.println("The programme will exit now. Goodbye!");
        scanner.close();
    }
}
