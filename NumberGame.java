import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Random random = new Random();

        //creating computer input
        int number;
        number = random.nextInt(1, 11);

        //creating user input
        Scanner scanner = new Scanner(System.in);
        int user = 0;
        int i;

        //game play
        System.out.println("You have 10 attempts to guess the computer's number!");
        for (i = 1; i <= 10; i++) {
            System.out.print("Choose a number between 1 and 10: ");
            user = scanner.nextInt();
            if (user != number) {
                System.out.println("You chose: " + user);
                System.out.println("Attempt: " + i);

                if (user > number) {
                    System.out.println("Too High");
                } else if (user < number) {
                    System.out.println("Too Low");
                }
            } else {
                System.out.println("Congrats!");
                System.out.println("Attempt: " + i);
                break;
            }
            if (user != number && i == 10) {
                System.out.println("You ran out of tries! The number was " + number);
            }
        }
    }
}
