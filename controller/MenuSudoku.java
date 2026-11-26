package controller;

import assistants.GeneralisedExceptionHandling;
import inputSudoku.ManualInputSudoku;
import sudokuSolve.PlayerSolveSudoku;
import viewSudoku.ViewSudoku;
import java.util.Scanner;


public class MenuSudoku 
{

    public static final Scanner SCANNER = new Scanner(System.in);

    public static void mainMenu()
    {
        //this section serves to give the user options
        System.out.println("Hello and welcome to the programme.");

        System.out.println("But first, what is your name?");
        String forename = SCANNER.nextLine();

        System.out.println("Welcome to the programme, " + forename + ".\nNow, let's begin...");

        System.out.println("In this programme, you have four choices:\nOption 1: Input a sudoku\nOption 2: Solve the sudoku yourself\nOption 3: View your sudokus");
        int option = 0;
        String proceed = "yes";
        
        while(proceed.equals("yes"))
        {
            do
            {
                System.out.println("Please select the options, from 1 to 3.");
                option = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            }
            while(!((option == 1) || (option == 2) || (option == 3) || (option == 4)));

            System.out.println("Thank you. You have selected option number " + option + ".\n");
            
            switch(option)
            {
                case 1:
                    ManualInputSudoku.inputSudoku(); 
                    break;
            
                case 2:
                    PlayerSolveSudoku.playerSolveSudoku(); 
                    break;
            
                case 3:
                    ViewSudoku.viewSudokuChoice(); 
                    break;
            }

            System.out.println("Do you want to proceed with the programme?");
            proceed = SCANNER.nextLine().toLowerCase();
        }

        System.out.println("The programme will exit now. Goodbye!");
        SCANNER.close();
    }
}
