import java.util.Scanner;

public class Main 
{
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) 
    {
        titleScreen();
        
        int valor = 0;

        while(valor != 4)
        {
            menuScreen();
            valor = Integer.parseInt(sc.nextLine());

            if(valor == 1)
            {
                gamePlay();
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

    public static void menuScreen()
    {
        System.out.println("1. Play");
        System.out.println("2. Change Difficulty");
        System.out.println("3. Highscore");
        System.out.println("4. Exit");
        System.out.println("");
        System.out.print("CHOOSE AN OPTION: ");
    }

    public static void gamePlay()
    {
        int value = (int)(Math.random()*(20 - 1 + 1) + 1);
        int attempts = 1;
        int guess;
        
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
    }
}
