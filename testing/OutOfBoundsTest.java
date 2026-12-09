package testing;

import testing.MasterTester.PassFailMetrics;
import assistants.GeneralisedExceptionHandling;

public class OutOfBoundsTest implements PassFailMetrics
{
    public static void outOfBoundsTest()
    {   
        //second parameter is to make testing automatic
        System.out.println("\noutOfBoundsTest: shouldBeAccepted");

        GeneralisedExceptionHandling.outOfBoundsCheck(1, 1);
        MasterTester.checkTestResult("Returns 1 ", MasterTester.TESTRESULT);

        GeneralisedExceptionHandling.outOfBoundsCheck(9, 1);
        MasterTester.checkTestResult("Returns 9 ", MasterTester.TESTRESULT);

        System.out.println("\noutOfBoundsTest: shouldBeRejected");
        GeneralisedExceptionHandling.outOfBoundsCheck(10, 1);
        MasterTester.checkTestResult("Error message, 10 is out of bounds" , MasterTester.TESTRESULT);

        new OutOfBoundsTest().passFailMetrics(MasterTester.PASSED, MasterTester.FAILED);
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
