public class MenuSudoku 
{
    public static void mainMenu()
    {
        //this section serves to give the user options

        System.out.println("In this programme, you have four choices:\nOption 1: Input a sudoku\nOption 2: Let the computer solve the sudoku\nOption 3: View solved sudokus\nOption 4: Solve the sudoku yourself");
        int option = 0;
        String proceed = "yes";
        
        while(proceed.equals("yes"))
        {
            do
            {
                System.out.println("Please select the options, from 1 to 4.");
                option = GeneralisedExceptionHandling.inputMismatchExceptionCheck();
            }
            while(!((option == 1) || (option == 2) || (option == 3) || (option == 4)));

            System.out.println("Thank you. You have selected option number " + option + ".\n");
            
            switch(option)
            {
                case 1:
                    ManualInputSudoku.inputSudoku(); 
                    break;
            
                //case 2:
                    //ComputerSolveSudoku.computerSolveSudoku(scanner); 
                    //break;
            
                //case 3:
                    //viewSudoku(); 
                    //break;

                default:
                    PlayerSolveSudoku.playerSolveSudoku();
            }

            System.out.println("Do you want to proceed with the programme?");
            proceed = DigitalArtefact1.SCANNER.nextLine();
            proceed = proceed.toLowerCase();
        }

        System.out.println("The programme will exit now. Goodbye!");
        DigitalArtefact1.SCANNER.close();
    }
}
