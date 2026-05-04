import java.util.Scanner;

public class DoWhileTaskSolver {
    public static void main(String[] args) {
 //       findMax();
//        checkPassword();
//        printNumber();
//        waitingExit();
        countDigits();
    }

    public static void findMax() {
        Scanner scanner = new Scanner(System.in);

        int number;
        int max = 45678987;

        do {
            System.out.println("Введите число: ");
            number = scanner.nextInt();
            if (number < max && number >= 0) {
                max = number;
            }
        }while (number <= 0);

        System.out.println(max);
    }

    public static void checkPassword() {
        Scanner scanner = new Scanner(System.in);

        String password;

        do {
            System.out.println("Введите пароль: ");
            password = scanner.nextLine();
        }while (!password.equals("123"));

        System.out.println("Доступ разрешен.");
    }

    public static void printNumber() {
        int i = 1;

        do {
            System.out.println(i);
            i++;
        }while (i <= 10);
    }

    public static void waitingExit() {
        Scanner scanner = new Scanner(System.in);

        String command;

        do {
            command = scanner.nextLine();
        }while (!command.equals("exit"));

        System.out.println("Тест завершен");
    }

    public static void countDigits() {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        int count = 0;

        if (number == 0) {
            count = 1;
        } else {
            number = Math.abs(number);
            do {
                number = number / 10;
                count++;
            }while (number > 0);

            System.out.println(count);
        }
    }
}
