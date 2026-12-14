package testing;

import assistants.FileReadWriteAppend;
import sudokuSolve.SudokuSolver;
import testing.MasterTester.PassFailMetrics;


public class ValidatorInSudokuSolverTest implements PassFailMetrics
{
    public static boolean VALIDATORTESTRESULT;

    public static void inputTest()
    {
        final String fileName = "SudokuTest.txt";
        int[][] gridToBeTested = new int[9][9];
        FileReadWriteAppend.fileIntoSudokuGrid(fileName, gridToBeTested, 0, 8);


        SudokuSolver sudokuGameTest = new SudokuSolver(); //sets up sudoku object
        gridToBeTested = sudokuGameTest.initialiseBoard(gridToBeTested); //initialises board


        System.out.println("\nValidators: shouldBeValid");
        VALIDATORTESTRESULT = sudokuGameTest.validInRow(1, 2, true);
        MasterTester.checkTestResult("validInRow returns true", VALIDATORTESTRESULT);

        VALIDATORTESTRESULT = sudokuGameTest.validInCol(3, 3, true);
        MasterTester.checkTestResult("validInCol returns true", VALIDATORTESTRESULT);

        VALIDATORTESTRESULT = sudokuGameTest.validInBox(1, 2, 2, true);
        MasterTester.checkTestResult("validInBox returns true", VALIDATORTESTRESULT);

        System.out.println("\nValidators: shouldBeInvalid");
        VALIDATORTESTRESULT = sudokuGameTest.validInRow(3, 8, true);
        MasterTester.checkTestResult("validInRow returns false", !(VALIDATORTESTRESULT));

        VALIDATORTESTRESULT = sudokuGameTest.validInCol(8, 5, true);
        MasterTester.checkTestResult("validInCol returns false", !(VALIDATORTESTRESULT));

        VALIDATORTESTRESULT = sudokuGameTest.validInBox(1, 2, 5, true);
        MasterTester.checkTestResult("validInBox returns false", !(VALIDATORTESTRESULT));

        new ValidatorInSudokuSolverTest().passFailMetrics(MasterTester.PASSED, MasterTester.FAILED);
    }

    public void passFailMetrics(int PASSED, int FAILED)
        {
            System.out.println("\nValidator Test Results\n  Passed: " + PASSED + "\n  Failed: " + FAILED);
            if (FAILED == 0)
            {
                System.out.println("The logic behind the validators is sound.");
            }
            MasterTester.PASSED = 0; //otherwise adds on to outOfBoundsTest
            MasterTester.FAILED = 0;
        }
}
