import java.util.Scanner;

public class Main 
{
    private static Scanner sc = new Scanner(System.in);

    static int highScoreAttemptCount = 100;
    static int highScoreDifficulty = 1;
    public static void main(String[] args) 
    {
        
        int valor = 0; // Navigational value for main menu.
        int difficulty = 1; // Difficulty picker.

        while(valor != 4)
        {
            titleScreen();
            menuScreen(difficulty);
            valor = Integer.parseInt(sc.nextLine());

            if(valor == 1)
            {
                gamePlay(difficulty);
            }
            else if (valor == 2)
            {
                difficulty = difficultySelect(difficulty);
                System.out.println();
            }
            else if (valor == 3)
            {
                highScoreScreen();
            }
        }
    }

    public static void titleScreen()
    {
        System.out.println("   _____                     _                _____                      \n" + //
                        "  / ____|                   (_)              / ____|                     \n" + //
                        " | |  __ _   _  ___  ___ ___ _ _ __   __ _  | |  __  __ _ _ __ ___   ___ \n" + //
                        " | | |_ | | | |/ _ \\/ __/ __| | '_ \\ / _` | | | |_ |/ _` | '_ ` _ \\ / _ \\\n" + //
                        " | |__| | |_| |  __/\\__ \\__ \\ | | | | (_| | | |__| | (_| | | | | | |  __/\n" + //
                        "  \\_____|\\__,_|\\___||___/___/_|_| |_|\\__, |  \\_____|\\__,_|_| |_| |_|\\___|\n" + //
                        "                                      __/ |                              \n" + //
                        "    _                      _         |___/_____ _                        \n" + //
                        "   | |               /\\   | |           |  ____| |                       \n" + //
                        "   | |__  _   _     /  \\  | | _____  __ | |__  | | ___  _ __ ___ ____    \n" + //
                        "   | '_ \\| | | |   / /\\ \\ | |/ _ \\ \\/ / |  __| | |/ _ \\| '__/ _ \\_  /    \n" + //
                        "   | |_) | |_| |  / ____ \\| |  __/>  <  | |    | | (_) | | |  __// /     \n" + //
                        "   |_.__/ \\__, | /_/    \\_\\_|\\___/_/\\_\\ |_|    |_|\\___/|_|  \\___/___|    \n" + //
                        "           __/ |                                                         \n" + //
                        "          |___/                                                          ");
    }

    public static void menuScreen(int difficulty)
    {
        System.out.println("1. Play");
        System.out.print("2. Change Difficulty ");
        if (difficulty == 1)
            System.out.println("(Current: Easy)");
        else if (difficulty == 2)
            System.out.println("(Current: Medium)");
        else if (difficulty == 3)
            System.out.println("(Current: Hard)");
        else if (difficulty == 4)
            System.out.println("(Current: Impossible)");
        System.out.println("3. Highscore");
        System.out.println("4. Exit");
        System.out.println("");
        System.out.print("CHOOSE AN OPTION: ");
    }

    public static void gamePlay(int difficulty)
    {
        int attempts = 0;
        int guess;
        
        if (difficulty == 1) // Easy
        {
            int value = (int)(Math.random()*(20 - 1 + 1) + 1);
            do
            {
                System.out.print("Type a value between 1-20 - Attempt " + attempts + ": ");
                guess = Integer.parseInt(sc.nextLine());

                if (guess == value)
                {
                    System.out.println("You found it!");
                }
                else if (guess > value)
                {
                    System.out.println("Go lower!");
                }
                else if (guess < value)
                {
                    System.out.println("Go higher!");
                }

                attempts++;
            }
            while (guess != value);

            if (difficulty < highScoreDifficulty)
            {
            
            }
            else if (difficulty == highScoreDifficulty)
            {
                if (attempts < highScoreAttemptCount)
                {
                    highScoreAttemptCount = attempts;
                }
            }
            else if (difficulty > highScoreDifficulty)
            {
                highScoreAttemptCount = attempts;
                highScoreDifficulty = difficulty;
            }
        }
        else if (difficulty == 2) // Medium
        {
            int value = (int)(Math.random()*(20 - 1 + 1) + 1);
            do
            {
                System.out.print("Type a value between 1-20 - Attempt " + attempts + "/10: ");
                guess = Integer.parseInt(sc.nextLine());

                if (guess == value)
                {
                    System.out.println("You found it!");
                }
                else if (guess > value)
                {
                    System.out.println("Go lower!");
                }
                else if (guess < value)
                {
                    System.out.println("Go higher!");
                }

                attempts++;
            }
            while (guess != value && attempts < 11);

            if (attempts >= 11)
            {
                System.out.println("You failed.");
            }
            else if (difficulty < highScoreDifficulty)
            {
            
            }
            else if (difficulty == highScoreDifficulty)
            {
                if (attempts < highScoreAttemptCount)
                {
                    highScoreAttemptCount = attempts;
                }
            }
            else if (difficulty > highScoreDifficulty)
            {
                highScoreAttemptCount = attempts;
                highScoreDifficulty = difficulty;
            }
        }
        else if (difficulty == 3) // Hard
        {
            int value = (int)(Math.random()*(30 - 1 + 1) + 1);
            do
            {

                System.out.print("Type a value between 1-30 - Attempt " + attempts + "/10: ");
                guess = Integer.parseInt(sc.nextLine());

                if (guess == value)
                {
                    System.out.println("You found it!");
                }
                else if (guess > value)
                {
                    System.out.println("Go lower!");
                }
                else if (guess < value)
                {
                    System.out.println("Go higher!");
                }

                attempts++;
            }
            while (guess != value && attempts < 11);

            if (attempts >= 11)
            {
                System.out.println("You failed.");
            }
            else if (difficulty < highScoreDifficulty)
            {
            
            }
            else if (difficulty == highScoreDifficulty)
            {
                if (attempts < highScoreAttemptCount)
                {
                    highScoreAttemptCount = attempts;
                }
            }
            else if (difficulty > highScoreDifficulty)
            {
                highScoreAttemptCount = attempts;
                highScoreDifficulty = difficulty;
            }
            
        }
        else if (difficulty == 4) // Impossible
        {
            int value = (int)(Math.random()*(50 - 1 + 1) + 1);
            do
            {

                System.out.print("Type a value between 1-50 - Attempt " + attempts + "/10: ");
                guess = Integer.parseInt(sc.nextLine());

                if (guess == value)
                {
                    System.out.println("You found it!");
                }
                else if (guess > value)
                {
                    System.out.println("Go lower!");
                }
                else if (guess < value)
                {
                    System.out.println("Go higher!");
                }

                attempts++;
            }
            while (guess != value && attempts < 11);

            if (attempts >= 11)
            {
                System.out.println("You failed.");
            }
            else if (difficulty < highScoreDifficulty)
            {
            
            }
            else if (difficulty == highScoreDifficulty)
            {
                if (attempts < highScoreAttemptCount)
                {
                    highScoreAttemptCount = attempts;
                }
            }
            else if (difficulty > highScoreDifficulty)
            {
                highScoreAttemptCount = attempts;
                highScoreDifficulty = difficulty;
            }
        }
    }

    public static int difficultySelect(int difficulty)
    {
        System.out.println("--------------------");
        System.out.println("1. Easy - From 1-20 with unlimited tries and hints.");
        System.out.println("2. Medium - From 1-20 with ten limited tries and hints.");
        System.out.println("3. Hard - From 1-30 with ten limited tries and hints.");
        System.out.println("4. Impossible - From 1-50 with ten limited tries and hints.");
        System.out.println("NOTE: You get higher scores equivalent to your difficulty picked (i.e. Winning in Hard gives you more points than winning in Easy.");
        System.out.println("");
        System.out.println("CHOOSE AN OPTION: ");
        difficulty = Integer.parseInt(sc.nextLine());

        switch (difficulty)
        {
            case 1:
                System.out.println("Easy difficulty picked.");
                return 1;
            case 2:
                System.out.println("Medium difficulty picked.");
                return 2;
            case 3:
                System.out.println("Hard difficulty picked.");
                return 3;
            case 4:
                System.out.println("Impossible difficulty picked.");
                return 4;
            default:
                System.out.println("Pick again.");
                return difficultySelect(difficulty);
        }
    }

    public static void highScoreScreen()
    {
        System.out.println("--------------------");
        System.out.println("-Highscore-");
        System.out.println("Attempts: " + highScoreAttemptCount);
        if (highScoreDifficulty == 1)
            System.out.println("Difficulty: Easy");
        else if (highScoreDifficulty == 2)
            System.out.println("Difficulty: Medium");
        else if (highScoreDifficulty == 3)
            System.out.println("Difficulty: Hard");
        else if (highScoreDifficulty == 4)
            System.out.println("Difficulty: Impossible");
        System.out.println();
        System.out.print("GO BACK? (Type anything): ");
        sc.nextLine();
    }
}
