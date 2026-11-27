package viewSudoku;

import assistants.FileReadWriteAppend;
import assistants.PrintReadableSudoku;
import controller.MenuSudoku;

//error with solved still- 0s at end!
public class ViewSudoku 
{
    public static void viewSudokuChoice()
    {
        int[][] sudokuGridToView = new int[9][9]; 
        
        String viewSolvedOrUnsolved = "";
        String fileToBeViewedAsASudoku = "";

        while(!(viewSolvedOrUnsolved.equals("menu")||(fileToBeViewedAsASudoku.equals("menu"))))
        {
            System.out.println("\nWhat file would you like to view? To exit, enter 'menu' at any time.");
            fileToBeViewedAsASudoku = MenuSudoku.SCANNER.nextLine();

            System.out.println("\nWould you like to view the solved or unsolved sudoku?");
            viewSolvedOrUnsolved = MenuSudoku.SCANNER.nextLine();

            if(viewSolvedOrUnsolved.equals("unsolved"))
            {
                sudokuGridToView = FileReadWriteAppend.fileIntoSudokuGrid(fileToBeViewedAsASudoku, sudokuGridToView, 0, 8);
                System.out.println("\nYour unsolved sudoku:");
                PrintReadableSudoku.print2DArray(sudokuGridToView);
            }

            else if(viewSolvedOrUnsolved.equals("solved"))
            {
                sudokuGridToView = FileReadWriteAppend.fileIntoSudokuGrid(fileToBeViewedAsASudoku, sudokuGridToView, 11, 18);
                boolean sudokuNotEmpty = false; //is there a solved sudoku?

                for (int i = 0; i < sudokuGridToView.length; i++) //rows
                {  
                    for (int j = 0; j < sudokuGridToView[i].length; j++) //columns
                    {
                        if (sudokuGridToView[i][j] != 0)
                        {
                            sudokuNotEmpty = true;
                            break;
                        }
                    }
                }

                if(sudokuNotEmpty)
                {
                    System.out.println("\nYour solved sudoku:");
                    PrintReadableSudoku.print2DArray(sudokuGridToView);
                }
                else
                {
                    System.out.println("There is not a solved sudoku in this file.");
                }
            }

        }
    }
}
