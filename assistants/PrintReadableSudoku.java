package assistants;

public class PrintReadableSudoku
{
    public static void print2DArray(int[][] grid)  //prints the sudoku in a readable format
    {
        /* formatting the sudoku board into several 3x3 grids
            helps with solving the board */

        for (int i = 0; i < grid.length; i++) //rows
        {  
            if ((i % 3 == 0) && (i != 0))
            {
                System.out.println("---------------------");  
            }
            for (int j = 0; j < grid[i].length; j++) //columns
            {   
                if ((j % 3 == 0) && (j != 0))
                {
                    System.out.print("| ");  
                }
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}
