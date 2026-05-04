import java.util.Scanner;

public class WhileTaskSolver {
    public static void main(String[] args) {
//        calculatingTheFactorial();
//        printEvenNumber();
        countdown();
    }

    public static void calculatingTheFactorial() {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int result = 1;
        int i = 1;

        while (i <=n) {
            result = result * i;
            i++;
        }

        System.out.println(result);
    }

    public static void printEvenNumber() {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int i = 1;

        while (i <= n) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
            i++;
        }
    }

    public static void countdown() {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        while (n >=1) {
            System.out.println(n);
            n--;
        }
    }
}
