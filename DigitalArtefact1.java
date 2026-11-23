import java.util.Scanner;
//make 'if' brackets consistent
 
public class DigitalArtefact1
{
    public static final Scanner SCANNER = new Scanner(System.in);
    public static void main(String[] args)
    {

        System.out.println("Hello and welcome to the programme.");
        //DigitalArtefact1.SCANNER();

        System.out.println("But first, what is your name?");
        String forename = SCANNER.nextLine();

        System.out.println("Welcome to the programme, " + forename + ".\nNow, let's begin...");
        MenuSudoku.mainMenu();
        //scanner.close();
    }
}

