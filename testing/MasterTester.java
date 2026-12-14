package testing;

public class MasterTester 
{
    public static int PASSED;
    public static int FAILED;

    public static void main(String[] args)
    {
        System.out.println("--TESTING--");
        ValidatorInSudokuSolverTest.inputTest();
        OutOfBoundsTest.outOfBoundsTest();
    }
   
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
//Learned through lecture, consolidated through an article on GeeksForGeeks/W3Schools
