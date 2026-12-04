package testing;

import sudokuSolve.SudokuSolver;
import testing.MasterTester.PassFailMetrics;
import assistants.FileReadWriteAppend;


public class ValidatorInSudokuSolverTest implements PassFailMetrics
{

    public static void inputTest()
    {
        final String fileName = "SudokuTest.txt";
        int[][] gridToBeTested = new int[9][9];
        FileReadWriteAppend.fileIntoSudokuGrid(fileName, gridToBeTested, 0, 8);


        SudokuSolver sudokuGameTest = new SudokuSolver();
        gridToBeTested = sudokuGameTest.initialiseBoard(gridToBeTested);


        System.out.println("\nValidators: shouldBeValid");
        MasterTester.TESTRESULT = sudokuGameTest.validInRow(1, 2);
        MasterTester.checkTestResult("validInRow returns true", MasterTester.TESTRESULT);

        MasterTester.TESTRESULT = sudokuGameTest.validInCol(3, 3);
        MasterTester.checkTestResult("validInCol returns true", MasterTester.TESTRESULT);

        MasterTester.TESTRESULT = sudokuGameTest.validInBox(1, 2, 2);
        MasterTester.checkTestResult("validInBox returns true", MasterTester.TESTRESULT);

        //see instructions in SudokuSolver.java
        System.out.println("\nValidators: shouldBeInvalid");
        MasterTester.TESTRESULT = sudokuGameTest.validInRow(3, 8);
        MasterTester.checkTestResult("validInRow returns false", !MasterTester.TESTRESULT);

        MasterTester.TESTRESULT = sudokuGameTest.validInCol(8, 5);
        MasterTester.checkTestResult("validInCol returns false", !MasterTester.TESTRESULT);

        MasterTester.TESTRESULT = sudokuGameTest.validInBox(1, 2, 5);
        MasterTester.checkTestResult("validInBox returns false", !MasterTester.TESTRESULT);

        new ValidatorInSudokuSolverTest().passedFailMetrics(MasterTester.PASSED, MasterTester.FAILED);
    }

    public void passedFailMetrics(int PASSED, int FAILED)
        {
            System.out.println("\nValidator Test Results\n  Passed: " + PASSED + "\n  Failed: " + FAILED);
            if (FAILED == 0)
            {
                System.out.println("The logic behind the validators is sound.");
            }
        }
}
