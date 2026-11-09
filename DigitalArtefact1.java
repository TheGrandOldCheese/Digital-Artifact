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

