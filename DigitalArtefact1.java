import java.util.Scanner;

//testing
//close scanner at end

public class DigitalArtefact1
{
    public static void main(String[] args)
    {
        System.out.println("Hello and welcome to the programme. Before we start, let's collect some data about you.");
        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your first name?");
        String forename = scanner.nextLine();

        System.out.println("What is your surname?");
        String surname = scanner.nextLine();

        System.out.println("Where do you work?");
        String employer = scanner.nextLine();

        System.out.println("How many years have you worked for " + employer + "?" );
        int timeWork = scanner.nextInt();


        System.out.println("Okay, all information has been gathered.");
        System.out.println("Welcome to the programme, " + forename + " " + surname +  ". Congratulations on working for " + employer + " for " + timeWork + " years.\nNow, let's begin...");

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        System.out.println("In this programme, you have four choices:\nOption 1: View your full name\nOption 2: View your employer\nOption 3: View years until retirement\nOption 4: Hear some personalised words of encouragement");
        int option = 0;
        String proceed = "yes";
        
        while(proceed.equals("yes"))
        {
            do
            {
                System.out.println("Please select the options, from 1 to 4.");
                option = scanner.nextInt();
                scanner.nextLine();
            }
            while(!((option == 1) || (option == 2) || (option == 3) || (option == 4)));

            System.out.println("Great job, " + forename + ". You have selected option number " + option + ".");
        
            switch(option)
            {
                case 1:
                    optionOne(forename, surname);
                    break;
            
                case 2:
                    optionTwo(employer);
                    break;
            
                case 3:
                    optionThree(timeWork);
                    break;

                default:
                    optionFour(forename);
            }

            System.out.println("Do you want to proceed?");
            proceed = scanner.nextLine();
            proceed = proceed.toLowerCase();
        }

        System.out.println("The programme will exit now. Goodbye!");
    }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

    private static void optionOne(String forename, String surname)
    {
        System.out.println("Your full name is: " + forename + " " + surname + ".");  
    }

    private static void optionTwo(String employer)
    {
        System.out.println("Your employer is: " + employer);  
    }

    private static void optionThree(int timeWork)
    {
        System.out.println("Most people work for 35 years, so you have " + (35-timeWork) + " to go.");  
    }

    private static void optionFour(String forename)
    {
        System.out.println("You are great, " + forename + "!");  
    }
}
