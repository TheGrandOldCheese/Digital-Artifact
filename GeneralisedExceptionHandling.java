import java.util.Scanner;

public class GeneralisedExceptionHandling 
{

  public static int inputMismatchExceptionCheck(Scanner scanner)
  {
    int value = 0;
    boolean checkState = false;
    
    do
    {
      try 
      {
        value = scanner.nextInt();
        scanner.nextLine();
        checkState = true;
      }
      catch(Exception e)
      {
        System.out.println("Error, inputMismatchException");
        scanner.nextLine();
      }
    }while(checkState == false);


    return value; //...otherwise the program continues as normal
  }

//-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

  public static int outOfBoundsCheck(Scanner scanner, int value)
  {
    boolean checkState = false;

   do
   {
    try
    {
      if (value < 0 || value > 9)
      {
        throw new outOfBounds("please enter two indexes to replace with a number between '1' and '9' inclusive.");
      }
      checkState = true;
    }
    catch(outOfBounds e) //this catches any numbers outside of 1 and 9
    {
      System.out.println("Error, " + e);
    }
   }while(checkState == false);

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

