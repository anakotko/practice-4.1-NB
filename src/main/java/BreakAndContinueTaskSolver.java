import java.util.Scanner;

public class BreakAndContinueTaskSolver {
    public static void main(String[] args) {
//        sumNumbers();
//        skippingNumbers();
//        positiveNumbers();
        stop();
    }

    public static void sumNumbers() {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;

        while (true) {
            int number = scanner.nextInt();

            if (number < 0) {
                break;
            }
            sum += number; // sum = sum + number;
        }
        System.out.println(sum);
    }

    public static void skippingNumbers() {
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.println(i);
        }
    }

    public static void positiveNumbers() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int number = scanner.nextInt();

            if (number < 0) {
                continue;
            }

            if (number == 0) {
                break;
            }

            System.out.println(number);
        }
    }

    public static void stop() {
        Scanner scanner = new Scanner(System.in);

        String command;

        while (true) {
            command = scanner.nextLine();
            if (command.equals("stop")) {
                System.out.println("Тест завершен");
                break;
            }
        }
    }
}
