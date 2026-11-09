import java.util.Scanner;

public class ComputerSolveSudoku {
    
        public static void computerSolveSudoku(Scanner scanner)  //computer solve
        {
            System.out.println("This option can only be accessed if if you have written a file using the first option.");
            System.out.println("If you do have a saved, uncompleted file, enter its name. For example, 'sudoku.txt'. Else, enter 'menu'.");
            String fileName = scanner.nextLine();
            fileName = fileName.toLowerCase();
            
            int[][] tempBoard = new int[9][9];


            if(fileName.contains("menu"))
                {
                    System.out.println("Returning to the main menu...");
                    MenuSudoku.mainMenu(); 
                }
            
            else
                {
                    SudokuFileReadandWrite.fileIntoSudokuGrid(fileName, tempBoard);
                }

            PrintReadableSudoku.print2DArray(tempBoard);
        }  
}
