package testing;
//get lecturer opinion

public class MasterTester 
{
    public static int PASSED = 0;
    public static int FAILED = 0;
    public static boolean TESTRESULT = true;

    static void checkTestResult(String descriptionOfTest, boolean condition)
    {
        if (condition)
        {
            PASSED++;
            System.out.println("  PASS: " + descriptionOfTest);
        }
        else
        {
            FAILED++;
            System.out.println("  FAILED: " + descriptionOfTest);
        }
    }

    interface PassedFailMetrics 
    {
        void passedFailMetrics(int PASSED, int FAILED);
    }
}
