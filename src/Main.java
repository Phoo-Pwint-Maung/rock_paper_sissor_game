void main()  {
    Scanner input = new Scanner(System.in);

    String[] items = {"rock","paper","scissors"};
    int playAgain;

    int playerChoice ;

    int winCount = 0;
    int loseCount = 0;
    int drawCount = 0;
    int totalPlay = 0;

    do {
        //Computer Random Choice
        Random random = new Random();
        int computerChoiceNum = random.nextInt(0,3);
        int computerChoice = computerChoiceNum + 1;


//Player Choice
        System.out.print("Enter your move : ( 1. rock , 2. paper , 3. scissors ) \nJust type number : " );
        playerChoice = input.nextInt();
        totalPlay++;
        System.out.println("You choose (" + items[playerChoice - 1] + ") Vs " +
                "(" + items[computerChoiceNum] + ") Computer Choose ");

        if(computerChoice == playerChoice){
            System.out.println("This Time : Draw");
            drawCount++;
        }else if (computerChoice == 1 && playerChoice == 3 ||
                computerChoice == 2 && playerChoice == 1  ||
                computerChoice == 3 && playerChoice == 2 )
        {
            System.out.println("This Time :  You Lose");
            loseCount++;
        }else {
            System.out.println("This Time : You Win !!!!!!! Congratulations ");
            winCount++;
        }

        System.out.println("Play again ( 1. yes/ 2. no):");
        playAgain = input.nextInt();

    }while (playAgain == 1);

    System.out.println("\nThanks for Playing !!! \n" +
            "Draw : " + drawCount +
            "\nWin : " + winCount +
            "\nLose : " + loseCount +
            "\nTotal play : " + totalPlay);


    input.close();
}

