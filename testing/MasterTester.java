package testing;

public class MasterTester 
{
    public static int PASSED = 0;
    public static int FAILED = 0;
   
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

    interface PassFailMetrics 
    {
        void passFailMetrics(int PASSED, int FAILED);
    }
}

//Why an interface?
//My testers both require a conclusion that has the same properties yet slightly different messages
