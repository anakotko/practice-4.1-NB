import java.util.Scanner;

public class IfElseTaskSolver {

    public static void main(String[] args) {

 //       findNumberSign();
 //       findMax();
//        printGrade();
//        checkParity();
//        checkDiscount();
        checkTestResult();
    }

    public static void findNumberSign() {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        if (number > 0 ) {
            System.out.println("Число положительное");
        } else if (number < 0 ) {
            System.out.println("Число отрицательное");
        } else {
            System.out.println("Число равно нулю");
        }
    }

    public static void findMax() {
        Scanner scanner = new Scanner(System.in);

        int number1 = scanner.nextInt();
        int number2 = scanner.nextInt();

//        if (number1 > number2) {
//            System.out.println(number1);
//        } else {
//            System.out.println(number2);
//        }

//        int result = (number1 > number2) ? number1 : number2;
//        System.out.println(result);

        System.out.println(Math.max(number1, number2));
    }

    public static void printGrade() {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        String grade = "";

        switch (number) {
            case 1, 2:
                grade = "Неудовлетворительно";
                break;
            case 3:
                grade = "Удовлетворительно";
                break;
            case 4:
                grade = "Хорошо";
                break;
            case 5:
                grade = "Отлично";
                break;
            default:
                grade = "Несуществующая оценка";
        }

        System.out.println(grade);
    }

    public static void checkParity() {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
//        String parity = "";
//
//        if (number % 2 == 0) {
//            parity = "Четное";
//        } else {
//            parity = "Нечетное";
//        }

        String parity = (number % 2 == 0) ? "Четное" : "Нечетное";

        System.out.println(parity);
    }

    public static void checkDiscount() {
        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();

        if (age < 18) {
            System.out.println("Ваша скидка составляет: 25%");
        } else if (age > 65) {
            System.out.println("Ваша скидка составляет: 30%");
        } else {
            System.out.println("У вас нет скидки");
        }
    }

    public static void checkTestResult() {
        Scanner scanner = new Scanner(System.in);

        int result = scanner.nextInt();
        String grade = "";

        if (result < 60) {
            grade = "Неудовлетворительно";
        } else if (result >=60 && result <= 74) {
            grade = "Удовлетворительно";
        } else if (result >= 75 && result<= 89) {
            grade = "Хорошо";
        } else {
            grade = "Отлично";
        }

        System.out.println(grade);
    }
}
