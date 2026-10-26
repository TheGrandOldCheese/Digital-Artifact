import java.util.Scanner;

public class GreetingPage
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

        scanner.close();
    }
}
