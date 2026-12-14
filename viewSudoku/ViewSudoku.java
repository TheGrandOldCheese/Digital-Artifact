package viewSudoku;

import assistants.FileReadWriteAppend;
import assistants.PrintReadableSudoku;
import controller.MenuSudoku;

public class ViewSudoku 
{
    public static void viewSudokuChoice()
    {
        int[][] sudokuGridToView = new int[9][9]; 
        String returnToMenuChoice = "";

        while(!(returnToMenuChoice.equals("menu")))
        {
            System.out.println("\nWhat file would you like to view?");
            String fileToBeViewedAsASudoku = MenuSudoku.SCANNER.nextLine();

            System.out.println("\nWould you like to view the solved or unsolved sudoku?");
            String viewSolvedOrUnsolved = MenuSudoku.SCANNER.nextLine();

            if(viewSolvedOrUnsolved.equals("unsolved"))
            {
                sudokuGridToView = FileReadWriteAppend.fileIntoSudokuGrid(fileToBeViewedAsASudoku, sudokuGridToView, 0, 8); //last two integers are the range of the unsolved sudoku in the text file
                System.out.println("\nYour unsolved sudoku:");
                PrintReadableSudoku.print2DArray(sudokuGridToView);
            }

            else if(viewSolvedOrUnsolved.equals("solved"))
            {
                sudokuGridToView = FileReadWriteAppend.fileIntoSudokuGrid(fileToBeViewedAsASudoku, sudokuGridToView, 10, 18); //last two integers are the range of the solved sudoku in the text file

                if(isSudokuEmpty(sudokuGridToView)) //is there a solved sudoku in the file?
                {
                    System.out.println("\nYour solved sudoku:");
                    PrintReadableSudoku.print2DArray(sudokuGridToView);
                }
                else
                {
                    System.out.println("There is not a solved sudoku in this file.");
                }
            }

            System.out.println("\nWould you like to return to the main menu? If so, enter 'menu'.");
            returnToMenuChoice = MenuSudoku.SCANNER.nextLine().toLowerCase();
        }
    }

    private static boolean isSudokuEmpty(int[][] sudokuGridToView)
    {
        for (int i = 0; i < sudokuGridToView.length; i++) //rows
            {  
                for (int j = 0; j < sudokuGridToView[i].length; j++) //columns
                    {
                        if (sudokuGridToView[i][j] != 0) 
                            {
                                return true;
                            }   
                    }
            }
            return false; //no solved sudoku in the file
    }
}