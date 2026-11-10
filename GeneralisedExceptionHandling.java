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
      System.out.println("Error, inputMismatchException: please enter two indexes to replace with a number between '1' and '9' inclusive.");
      scanner.nextLine();  //without this, there would be an infinite loop of the catch and 'Column:'
      checkState = true;
      //continue;
    }

    if (checkState)  //if an error is found...
    {
      MenuSudoku.mainMenu();  //...the code resets (WORK ON THIS)...
    }

    return value; //...otherwise the program continues as normal
    
  }
}
