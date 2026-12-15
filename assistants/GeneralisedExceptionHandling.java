package assistants;

import controller.MenuSudoku;

public class GeneralisedExceptionHandling 
{

  public static int inputMismatchExceptionCheck()
  {
    int value = 0;
    boolean checkState = false;
    
    do
    {
      try 
      {
        value = MenuSudoku.SCANNER.nextInt();
        MenuSudoku.SCANNER.nextLine();
        checkState = true;
      }
      catch(Exception e)
      {
        System.out.println("Error, inputMismatchException");
        MenuSudoku.SCANNER.nextLine();
      }
    }while(checkState == false);
    return value; //...otherwise the program continues as normal
  }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

  public static int outOfBoundsCheck(int value, boolean isTestOccurring)
  {
    while(value < 0 || value >= 9)
    {
      try
      {
            throw new outOfBounds("please enter two indexes to replace with a number between '1' and '9' inclusive.");
      }
      catch(outOfBounds e) //this catches any numbers outside of 1 and 9
      {
        if (isTestOccurring) //makes testing automatic (see earlier commits)
        {
          return -1; //error is thrown
        }
        System.out.println("Error, " + e);
        value = GeneralisedExceptionHandling.inputMismatchExceptionCheck() - 1; //forces loop in previous method until user inputs a correct integer
      }
    }
    return value;
  }
  
  static class outOfBounds extends Exception  //custom exception
    {
        public outOfBounds(String errorMessage)
        {
            super(errorMessage);  
        }
    }
}

//I learned how to create the custom exception class through YouTube videos
