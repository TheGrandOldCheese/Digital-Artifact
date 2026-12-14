package assistants;

import controller.MenuSudoku;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class FileReadWriteAppend 
{
    public static void writeSudokuIntoFile(int[][] sudokuGrid, String sudokuName)
    {
        try
        {
            BufferedWriter writer = new BufferedWriter(new FileWriter(sudokuName + ".txt"));
            writer.write(stringBuild(sudokuGrid).toString());  //saves the string representation of the board
            writer.close();
            System.out.println("\nThe file " + sudokuName + ".txt has been saved. Happy puzzling!\nReturning to the main menu...");
        }
        catch(IOException e)
        {
            System.out.println("Error writing file.");
        }
    }
        
    public static int[][] fileIntoSudokuGrid(String fileName, int[][] tempGrid, int rowStart, int rowEnd)
    {
       try(BufferedReader reader = new BufferedReader(new FileReader(fileName)))
        {
            String line = "";
            int row = 0;
            int rowCount = 1;

            while((line = reader.readLine()) != null && (rowStart <= rowEnd))
            {
                //if the user wanted the unsolved sudoku, 'rowStart == 0'
                //otherwise, rowCount will increment until it reaches the start of the solved sudoku
                if ((rowStart == 0) || (rowCount > rowStart))
                {
                    String[] cols = line.split(","); //puts file into a long, single list
                    int column = 0;
                    for(String c: cols)
                    {
                        tempGrid[row][column] = Integer.parseInt(c); //converts String to primitive int
                        column++;
                    }
                    rowStart++;
                    row++;
                }
                rowCount++;
            }
            reader.close(); 
        }
        catch (IOException e)
        {
            System.out.println("Error reading file.");
            MenuSudoku.mainMenu();
        }
        return tempGrid;
    }

    public static void appendFileIntoSudoku(String fileName, int[][] solvedBoard)
    {
        try
        {
            BufferedWriter appender = new BufferedWriter(new FileWriter(fileName, true));
            appender.write("\n---Solved Sudoku---\n");

            appender.write(stringBuild(solvedBoard).toString());  //saves the string representation of the board
            appender.close();
            System.out.println("Your solved sudoku has been appended to " + fileName +".");
        }
        catch(IOException e)
        {
            System.out.println("Error appending to file.");
        }
    }

    private static StringBuilder stringBuild(int[][] sudokuGrid) //made into its own method to avoid code duplication in appendFileIntoSudoku and writeSudokuIntoFile
    {
        StringBuilder builder = new StringBuilder(); 
        for(int i = 0; i < sudokuGrid.length; i++)  //row
            {
                for(int j = 0; j < sudokuGrid.length; j++) //column
                    {
                        builder.append(sudokuGrid[i][j]+""); //appends to the output string...
                        if(j < sudokuGrid.length - 1) //...if it isn't the last row element
                            builder.append(",");  //separates numbers by commas (useful for reading file)
                    }
                    builder.append("\n"); //new line
            }
        return builder;
    }
}

//Why StringBuilder()?
//It enables me to edit a string many times, faster.

//Why BufferedReader/Writer?
//Good for the text file size

//Found each on StackOverflow