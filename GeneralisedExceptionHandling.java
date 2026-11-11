import java.util.Scanner;

public class GeneralisedExceptionHandling 
{

  public static int inputMismatchExceptionCheck(Scanner scanner)
  {
    int value = 0;
    boolean checkState = false; //this determines whether an exception has been caught
    
    try 
    {
      value = scanner.nextInt();
    }
    catch(Exception e)
    {
      System.out.println("Error, inputMismatchException");
      scanner.nextLine();
      checkState = true;
    }

    if (checkState)  //if an error is found...
    {
      MenuSudoku.mainMenu(scanner);  //...the code resets (WORK ON THIS)...
    }

    return value; //...otherwise the program continues as normal
  }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

  public static int outOfBoundsCheck(Scanner scanner, int value)
  {
    boolean checkState = false;

    try
    {
        if (value < 0 || value >= 9)
        throw new outOfBounds("please enter two indexes to replace with a number between '1' and '9' inclusive.");
    }
    catch(outOfBounds e) //this catches any numbers outside of 1 and 9
    {
        System.out.println("Error, " + e);
        checkState = true;
    }

    if (checkState)  //if an error is found...
    {
        MenuSudoku.mainMenu(scanner);  //...the code resets (WORK ON THIS)...
    }
    
    return value;  //...otherwise the program continues as normal
  }
  
  static class outOfBounds extends Exception  //custom exception
    {
        public outOfBounds(String errorMessage)
        {
            super(errorMessage);  
        }
    }
}

