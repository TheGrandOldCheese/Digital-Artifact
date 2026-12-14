package testing;

import testing.MasterTester.PassFailMetrics;
import assistants.GeneralisedExceptionHandling;

public class OutOfBoundsTest implements PassFailMetrics
{
    public static int NUMTEST;

    public static void outOfBoundsTest()
    {   
        //second parameter is to make testing automatic
        System.out.println("\noutOfBoundsTest: shouldBeAccepted");

        NUMTEST = GeneralisedExceptionHandling.outOfBoundsCheck(1, true);
        MasterTester.checkTestResult("Returns 1 ", numTestResult(NUMTEST));

        NUMTEST = GeneralisedExceptionHandling.outOfBoundsCheck(9, true);
        MasterTester.checkTestResult("Returns 9 ", numTestResult(NUMTEST));

        System.out.println("\noutOfBoundsTest: shouldBeRejected");
        NUMTEST = GeneralisedExceptionHandling.outOfBoundsCheck(10, true);
        MasterTester.checkTestResult("Error message, 10 is out of bounds" , !(numTestResult(NUMTEST)));

        new OutOfBoundsTest().passFailMetrics(MasterTester.PASSED, MasterTester.FAILED);
    }

    public static boolean numTestResult(int NUMTEST)
    {
        if (NUMTEST == -1)
        {
            return false; //error thrown
        }
        else
        {
            return true; //no error
        }
    }

    public void passFailMetrics(int PASSED, int FAILED)
    {
        System.out.println("\nOut of Bounds Test Results\n  Passed: " + PASSED + "\n  Failed: " + FAILED);
        if (FAILED == 0)
            {
                System.out.println("The logic behind the custom exception handling class 'outOfBoundsCheck' is sound.");
            }
    }
}

//I was advised that I did not need to test my try-catches
//Hence this is the only unit test for a try-catch
//However, I had already coded this, so have left it

//No need to test for non-integer inputs; that is handled by inputMismatchExceptionCheck