import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Вычислить сложный процент");
        System.out.println("2 - Найти процент для достижения числа");
        System.out.print("Выбор: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Начальное число: ");
            double p = sc.nextDouble();
            System.out.print("Процент: ");
            double r = sc.nextDouble();
            System.out.print("Количество периодов: ");
            int n = sc.nextInt();

            double result = p * Math.pow(1 + r / 100, n);
            System.out.printf("Итоговое число: %.2f%n", result);
        } 
        
        // Обратная задача     
        else if (choice == 2) {
            System.out.print("Начальное число: ");
            double p = sc.nextDouble();
            System.out.print("Целевое число: ");
            double a = sc.nextDouble();
            System.out.print("Количество периодов: ");
            int n = sc.nextInt();

            double r = (Math.pow(a / p, 1.0 / n) - 1) * 100;
            System.out.printf("Требуемый процент: %.2f%%%n", r);
        } else {
            System.out.println("Неверный выбор");
        }

        sc.close();
    }
}
