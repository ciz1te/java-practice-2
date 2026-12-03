import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите число от 1 до 100");
        int number = new Random().nextInt(100) + 1;
        int attempts = 0;
        boolean guessed = false;

        while (attempts < 10 && !guessed) {
            System.out.println("Введите число от 1 до 100");
            int userNumber = in.nextInt();
            attempts += 1;

            if (userNumber < 1 || userNumber > 100) {
                System.out.println("Число должно быть от 1 до 100");
                attempts -= 1;
            } else if (userNumber < number) {
                System.out.println("Мое число больше");
            }
            else if (userNumber > number) {
                System.out.println("Мое число меньше");
            }
            else {
                System.out.println("Вы угадали и потратили " + attempts + " попыток");
                guessed = true;
            }
            if (attempts == 10){
                System.out.println("Загаданное число было:" + number);
            }
            }
        }
    }

