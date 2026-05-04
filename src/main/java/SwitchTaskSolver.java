import java.util.Scanner;

public class SwitchTaskSolver {

    public static void main(String[] args) {
//        checkDayOfWeek();
//        ticketsCost();
//        AFGrade();
//        textCommand();
        calculate();
    }

    public static void checkDayOfWeek() {
        Scanner scanner = new Scanner(System.in);

        int day = scanner.nextInt();
        String nameOfDay = "";

        switch (day) {
            case 1:
                nameOfDay = "Понедельник";
                break;
            case 2:
                nameOfDay = "Вторник";
                break;
            case 3:
                nameOfDay = "Среда";
                break;
            case 4:
                nameOfDay = "Четверг";
                break;
            case 5:
                nameOfDay = "Пятница";
                break;
            case 6:
                nameOfDay = "Суббота";
                break;
            case 7:
                nameOfDay = "Воскресенье";
                break;
            default:
                nameOfDay = "Несуществующий день недели";
        }
        System.out.println(nameOfDay);
    }

    public static void ticketsCost() {
        Scanner scanner = new Scanner(System.in);

        int day = scanner.nextInt();
        String cost = "";

//        switch (day) {
//            case 1, 2, 3, 4, 5:
//                cost = "Стоимость билета в кино: 300 рублей";
//                break;
//            case 6, 7:
//                cost = "Стоимость билета в кино: 450 рублей";
//                break;
//            default:
//                cost = "Неверный день недели";
//        }

        if (day >= 1 && day <= 5) {
            cost = "Стоимость билета в кино: 300 рублей";
        } else if (day >= 6 && day <= 7) {
            cost = "Стоимость билета в кино: 450 рублей";
        }else {
            cost = "Неверный день недели";
        }
        System.out.println(cost);
    }

    public static void AFGrade() {
        Scanner scanner = new Scanner(System.in);

        int score = scanner.nextInt();
        String grade = "";

//        switch (score / 10) {
//            case 10, 9:
//                grade = "A";
//                break;
//            case 8:
//                grade = "B";
//                break;
//            case 7:
//                grade = "C";
//                break;
//            case 6:
//                grade = "D";
//                break;
//            default:
//                grade = "F";
//        }

        if (score >= 90 && score <= 100) {
            grade = "A";
        } else if (score >= 80 && score <= 89) {
            grade = "B";
        } else if (score >= 70 && score <= 79) {
            grade = "C";
        } else if (score >= 60 && score <= 69) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println(grade);
    }

    public static void textCommand() {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine().toUpperCase();
        Command command = Command.valueOf(input);
        String message = "";

        switch (command) {
            case START -> message = "Система запущена";
            case STOP -> message = "Система остановлена";
            case RESTART -> message = "Система перезапущена";
            case STATUS -> message = "Статус системы";
            default -> message = "Неизвестная команда";
        }

        System.out.println(message);
    }

    public static void calculate() {
        Scanner scanner = new Scanner(System.in);

        int number1 = scanner.nextInt();
        String op = scanner.next();
        int number2 = scanner.nextInt();

        int result;

        switch (op) {
            case "+":
                result = number1 + number2;
                break;
            case "-":
                result = number1 - number2;
                break;
            case "*":
                result = number1 * number2;
                break;
            case "/":
                if (number2 == 0) {
                    System.out.println("Делить на 0 нельзя");
                    return;
                }
                result = number1 / number2;
                break;
            default:
                System.out.println("Неизвестная команда");
                return;
        }
        System.out.println(result);
    }
}
