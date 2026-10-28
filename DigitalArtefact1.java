import java.util.Scanner;

//this code is an approximate plan, and may not be kept to.

public class DigitalArtefact1
{
    public static void main(String[] args) 
    {

        //this section acts as an introduction to the code
        System.out.println("Hello and welcome to the programme. This programme will attempt to attempt to solve your inputted sudoku.");
        Scanner scanner = new Scanner(System.in);

        System.out.println("But first, what is your name?");
        String forename = scanner.nextLine();

        System.out.println("Welcome to the programme, " + forename + ".\nNow, let's begin...");

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //this section serves to give the user options
        System.out.println("In this programme, you have four choices:\nOption 1: Input a sudoku\nOption 2: Let the computer solve the sudoku\nOption 3: View solved sudoukus\nOption 4: Solve the sudoku yourself ");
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
                    System.out.println("Please enter a number between 1 and 4."); //exceptions are caught here.
                }

                scanner.nextLine();
            }
            while(!((option == 1) || (option == 2) || (option == 3) || (option == 4)));

            System.out.println("Great job, " + forename + ". You have selected option number " + option + ".");
        
            switch(option)
            {
                case 1:
                    optionOne();
                    break;
            
                case 2:
                    optionTwo();
                    break;
            
                case 3:
                    optionThree();
                    break;

                default:
                    optionFour();
            }

            System.out.println("Do you want to proceed?");
            proceed = scanner.nextLine();
            proceed = proceed.toLowerCase();
        }

        System.out.println("The programme will exit now. Goodbye!");
    }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void optionOne()
    {
        System.out.println("a");  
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
}
