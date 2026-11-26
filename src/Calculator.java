
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        double result = scanner.nextDouble();

        while (true) {
            System.out.println("Текущий результат: " + result);
            System.out.print("Введите операцию (+, -, *, /), C - сброс, S - выход: ");

            String operation = scanner.next();

            if (operation.equalsIgnoreCase("s")) {
                System.out.println("Калькулятор выключен.");
                break;
            }

            if (operation.equalsIgnoreCase("c")) {
                result = 0;
                System.out.println("Результат сброшен.");

                System.out.print("Введите первое число: ");
                result = scanner.nextDouble();
                continue;
            }

            if (!operation.equals("+") && !operation.equals("-")
                    && !operation.equals("*") && !operation.equals("/")) {
                System.out.println("Ошибка: неизвестная операция!");
                continue;
            }

            System.out.print("Введите второе число: ");
            double secondNumber = scanner.nextDouble();

            switch (operation) {
                case "+":
                    result += secondNumber;
                    break;
                case "-":
                    result -= secondNumber;
                    break;
                case "*":
                    result *= secondNumber;
                    break;
                case "/":
                    if (secondNumber == 0) {
                        System.out.println("Ошибка: делить на ноль нельзя!");
                        continue;
                    }
                    result /= secondNumber;
                    break;
            }

            System.out.println("Результат: " + result);
        }

        scanner.close();
    }
}
