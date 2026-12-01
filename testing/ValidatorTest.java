package testing;

import sudokuSolve.SudokuSolver;
import assistants.FileReadWriteAppend;
import assistants.PrintReadableSudoku;

public class ValidatorTest
{
    static int passed = 0;
    static int failed = 0;


    static void check(String description, boolean condition)
    {
        if (condition)
        {
            passed++;
            System.out.println("  PASS: " + description);
        }
        else
        {
            failed++;
            System.out.println("  FAILED: " + description);
        }
    }

    public static void inputTest()
    {
        final String fileName = "SudokuTest.txt";
        int[][] gridToBeTested = new int[9][9];
        FileReadWriteAppend.fileIntoSudokuGrid(fileName, gridToBeTested, 0, 8);
        //PrintReadableSudoku.print2DArray(gridToBeTested);

        SudokuSolver sudokuGameTest = new SudokuSolver();
        gridToBeTested = sudokuGameTest.initialiseBoard(gridToBeTested);

        //not working?
        System.out.println("inputShouldBeValid");
        boolean resultForValidInRow = new SudokuSolver().validInRow(1, 2);
        check("validInRow returns true", resultForValidInRow);

        boolean resultForValidInCol = new SudokuSolver().validInCol(3, 3);
        check("validInCol returns true", resultForValidInCol);

        boolean resultForValidInBox = new SudokuSolver().validInBox(1, 2, 2);
        check("validInBox returns true", resultForValidInBox);


        System.out.println("inputShouldBeInvalid");
        boolean resultInvalidForValidInRow = new SudokuSolver().validInRow(3, 8);
        check("validInRow returns false", !resultInvalidForValidInRow);

        boolean resultInvalidForValidInCol = new SudokuSolver().validInCol(8, 5);
        check("validInCol returns false", !resultInvalidForValidInCol);

        boolean resultInvalidForValidInBox = new SudokuSolver().validInBox(1, 2, 5);
        check("validInBox returns false", !resultInvalidForValidInBox);
    }

}
