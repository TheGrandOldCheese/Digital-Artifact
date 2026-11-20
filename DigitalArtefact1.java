import java.util.Scanner;
//make 'if' brackets consistent
 
public class DigitalArtefact1
{
    public static void main(String[] args)
    {

        System.out.println("Hello and welcome to the programme.");
        Scanner scanner = new Scanner(System.in);

        System.out.println("But first, what is your name?");
        String forename = scanner.nextLine();

        System.out.println("Welcome to the programme, " + forename + ".\nNow, let's begin...");
        MenuSudoku.mainMenu(scanner);
        scanner.close();
    }
}

