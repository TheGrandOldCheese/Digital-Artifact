package controller;

import assistants.GeneralisedExceptionHandling;
import inputSudoku.ManualInputSudoku;
import java.util.Scanner;
import sudokuSolve.PlayerSolveSudoku;
import viewSudoku.ViewSudoku;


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

        String proceedWithProgram = "yes";
        int chooseMenuOptions;

        while(proceedWithProgram.equals("yes"))
        {
            System.out.println("In this programme, you have four choices:\nOption 1: Input a sudoku\nOption 2: Solve the sudoku yourself\nOption 3: View your sudokus");
            do
            {
                System.out.println("Please select the options, from 1 to 3.");
                chooseMenuOptions = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            }
            while(!((chooseMenuOptions == 1) || (chooseMenuOptions == 2) || (chooseMenuOptions == 3)));

            System.out.println("Thank you. You have selected option number " + chooseMenuOptions + ".\n");
            
            switch(chooseMenuOptions)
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
            proceedWithProgram = SCANNER.nextLine().toLowerCase();
        }

        System.out.println("The programme will exit now. Goodbye " + forename + "!");
        SCANNER.close();
    }
}
