package assistants;

import controller.MenuSudoku;
import testing.*;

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

  public static int outOfBoundsCheck(int value)
  {
    while(value < 0 || value > 9)
    {
      try
      {
            throw new outOfBounds("please enter two indexes to replace with a number between '1' and '9' inclusive.");
      }
      catch(outOfBounds e) //this catches any numbers outside of 1 and 9
      {
        System.out.println("Error, " + e);
        MasterTester.TESTRESULT = false;
        //comment the below if doing testing
        value = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
      }
      MasterTester.TESTRESULT = true;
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


