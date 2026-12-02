package testing;

import sudokuSolve.SudokuSolver;
import assistants.FileReadWriteAppend;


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


        SudokuSolver sudokuGameTest = new SudokuSolver();
        gridToBeTested = sudokuGameTest.initialiseBoard(gridToBeTested);


        System.out.println("inputShouldBeValid");
        boolean resultForValidInRow = sudokuGameTest.validInRow(1, 2);
        check("validInRow returns true", resultForValidInRow);

        boolean resultForValidInCol = sudokuGameTest.validInCol(3, 3);
        check("validInCol returns true", resultForValidInCol);

        boolean resultForValidInBox = sudokuGameTest.validInBox(1, 2, 2);
        check("validInBox returns true", resultForValidInBox);


        System.out.println("inputShouldBeInvalid");
        //For testing purposes, abandonMoveOrChangeToZero is global
        //SudokuSolver.ABANDONMOVEORCHANGETOZERO = "abandon";

        boolean resultInvalidForValidInRow = sudokuGameTest.validInRow(3, 8);
        //SudokuSolver.ABANDONMOVEORCHANGETOZERO = "abandon";
        check("validInRow returns false", !resultInvalidForValidInRow);

        boolean resultInvalidForValidInCol = sudokuGameTest.validInCol(8, 5);
        //SudokuSolver.ABANDONMOVEORCHANGETOZERO = "abandon";
        check("validInCol returns false", !resultInvalidForValidInCol);

        boolean resultInvalidForValidInBox = sudokuGameTest.validInBox(1, 2, 5);
        check("validInBox returns false", !resultInvalidForValidInBox);
    }
