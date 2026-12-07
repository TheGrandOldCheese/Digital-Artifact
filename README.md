# **Sudoku Solver**

## **Development Order**
Each branch represents a major part of the code.
1. main
2. SudokuSolverBlueprint
3. SudokuSolverInputSudoku
4. SudokuSolverPlayerSolve
5. SudokuSolverViewSudoku
6. SudokuSolverTesting

## **Text Files**
There are also two text files that can be used to test the code.
I would recommend using 'NearlyComplete.txt' for solving the sudoku, as it takes a while to input numbers into the sudoku.

## **Testing**
### ValidatorinSudokuSolverTest
Within 'swapMove', comment 'abandonMoveOrChangeToZero = MenuSudoku.SCANNER.nextLine().toLowerCase()' (line 107), and uncomment 'abandonMoveOrChangeToZero = "abandon"' (106).
### OutOfBoundsTesst
Within 'outOfBoundsCheck', comment 'value = GeneralisedExceptionHandling.inputMismatchExceptionCheck();' (line 48) and uncomment 'break' (line 50).

