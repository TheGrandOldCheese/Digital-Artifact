package testing;

import assistants.GeneralisedExceptionHandling;

public class OutOfBoundsTest
{
    static int passed = 0;
    static int failed = 0;
    public static boolean TESTRESULT = true;

    static void check(String description, boolean result)
    {
        if (result == true)
        {
            System.out.println("  PASSED: " + description);
            passed++;
        }
        else
        {
            System.out.println("  FAILED: " + description);
            failed++;
        }
    }

    public static void outOfBoundsTest()
    {   
        //see instructions in GeneralisedExceptionHandling
        System.out.println("shouldBeAccepted");

        GeneralisedExceptionHandling.outOfBoundsCheck(1);
        check("Returns 1 ", TESTRESULT);

        GeneralisedExceptionHandling.outOfBoundsCheck(9);
        check("Returns 9 ", TESTRESULT);

        System.out.println("shouldBeRejected");
        GeneralisedExceptionHandling.outOfBoundsCheck(10);
        check("Error message, 10 is out of bounds" , TESTRESULT);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
