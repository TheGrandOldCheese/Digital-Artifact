package assistants;

import controller.MenuSudoku;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

//generalise builder?
public class FileReadWriteAppend 
{
    public static void writeSudokuIntoFile(int[][] sudokuGrid, String sudokuName)
    {
        StringBuilder builder = new StringBuilder(); 
        for(int i = 0; i < sudokuGrid.length; i++)  //row
            {
                for(int j = 0; j < sudokuGrid.length; j++) //column
                    {
                        builder.append(sudokuGrid[i][j]+""); //appends to the output string...
                        if(j < sudokuGrid.length - 1) //...if it isn't the last row element
                            builder.append(",");  //separates numbers by commas (useful for reading file in option 2)
                    }
                    builder.append("\n"); //new line
            }
            try
            {
                BufferedWriter writer = new BufferedWriter(new FileWriter(sudokuName + ".txt"));
                writer.write(builder.toString());  //saves the string representation of the board
                writer.close();
                System.out.println("\nThe file " + sudokuName + ".txt has been saved. Happy puzzling!\nReturning to the main menu...");
            }
            catch(IOException e)
            {
                System.out.println("Error writing file.");
            }
        }
        
    public static int[][] fileIntoSudokuGrid(String fileName, int[][] tempBoard)
    {
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName)))
        {
            String line = "";
            int row = 0;
            while((line = reader.readLine()) != null)
            {
                String[] cols = line.split(","); //puts file into a long, single list
                int column = 0;
                for(String c: cols)
                {
                    tempBoard[row][column] = Integer.parseInt(c); //converts String to primitive int
                    column++;
                }
                row++;
            }
            reader.close(); 
        }
        catch (IOException e)
        {
            System.out.println("Error reading file.");
            MenuSudoku.mainMenu();
        }
        return tempBoard;
    }

    public static void appendFileIntoSudoku(String fileName, int[][] solvedBoard)
    {

        StringBuilder builder = new StringBuilder(); 
        for(int i = 0; i < solvedBoard.length; i++)  //row
            {
                for(int j = 0; j < solvedBoard.length; j++) //column
                    {
                        builder.append(solvedBoard[i][j]+""); //appends to the output string...
                        if(j < solvedBoard.length - 1) //...if it isn't the last row element
                            builder.append(",");  //separates numbers by commas (useful for reading file in option 2)
                    }
                    builder.append("\n"); //new line
            }
            try
            {
                BufferedWriter appender = new BufferedWriter(new FileWriter(fileName, true));
                appender.write("\n\n---Solved Sudoku---\n\n");

                appender.write(builder.toString());  //saves the string representation of the board
                appender.close();
                System.out.println("Your solved sudoku has been appended to " + fileName +".");
            }
            catch(IOException e)
            {
                System.out.println("Error appending to file.");
            }
    }
}
