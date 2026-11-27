import java.util.Scanner;

public class GuessTheNumber
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.println("I'm thinking of a number between 1 and 10.");
        System.out.println("See if you can guess the number!");

        int secretNumber = 6;

        while(true)
        {
            System.out.print("Enter your guess: ");
            int userNumber = input.nextInt();

            if (userNumber == secretNumber)
            {
                System.out.println("Correct!");
                break;
            }
            else
            {
                System.out.println("Try again!");
            }
        }

        input.close();
    }
}