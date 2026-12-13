import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите выражение: ");
        String line = sc.nextLine().trim();
        String[] parts = line.split("\\s+");

        if (parts.length != 3) {
            System.out.println("Ошибка: неверный формат выражения");
            return;
        }

        double a = Double.parseDouble(parts[0]);
        String op = parts[1];
        double b = Double.parseDouble(parts[2]);

        double result;
        switch (op) {
            case "+": result = a + b; break;
            case "-": result = a - b; break;
            case "*": result = a * b; break;
            case "/":
                if (b == 0) {
                    System.out.println("Ошибка: деление на ноль");
                    return;
                }
                result = a / b;
                break;
            default:
                System.out.println("Ошибка: неизвестный оператор '" + op + "'");
                return;
        }

        System.out.println("Результат: " + result);
        sc.close();
    }
}