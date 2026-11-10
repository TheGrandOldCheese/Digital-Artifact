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
        System.out.println("Hello and welcome to the programme.");
        Scanner scanner = new Scanner(System.in);

        System.out.println("But first, what is your name?");
        String forename = scanner.nextLine();

        System.out.println("Welcome to the programme, " + forename + ".\nNow, let's begin...");  //use forename later

        MenuSudoku.mainMenu();
    }
//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

//GENERALISE EXCEPTION HANDLING
    private static void optionThree()  //view solved
    {
        System.out.println("c");  
    }

    private static void optionFour()  //player solve
    {
        System.out.println("c");  
    }


}

