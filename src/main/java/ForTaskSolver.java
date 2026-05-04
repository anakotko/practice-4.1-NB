import java.util.Scanner;

public class ForTaskSolver {

    public static void main(String[] args) {
//        numberAfterDivision();
//        sumNumbers();
//        multiplyTable();
//        checkNumberIsSimple();
        printNumbers();
    }

    public static void numberAfterDivision() {
        for (int i = 1; i < 100; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }

    public static void sumNumbers() {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int sum = 0;

        for (int i = 1; i <= number; i++) {
            sum = sum + number;
        }
        System.out.println(sum);
    }

    public static void multiplyTable() {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        for (int i = 0; i <= 10; i++) {
            System.out.println(
                    number + " x " + i + " = " + number * i);
        }
    }

    public static void checkNumberIsSimple() {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        boolean isPrime = true;

        for (int i = 2; i <= number; i++) {
            if (number % 2 == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(isPrime);
    }

    public static void printNumbers() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
