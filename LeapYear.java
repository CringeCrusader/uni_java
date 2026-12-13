import java.util.Scanner;

public class LeapYear {

    // Исключение
    static class InvalidYearException extends Exception {
        public InvalidYearException(String message) {
            super(message);
        }
    }


    static boolean isLeap(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Введите год: ");
            String line = sc.nextLine().trim();

            int year;
            try {
                year = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                throw new InvalidYearException("'" + line + "' - это не целое число");
            }

            if (year <= 0) {
                throw new InvalidYearException("Год должен быть положительным: " + year);
            }

            if (isLeap(year)) {
                System.out.println(year + " - високосный год");
            } else {
                System.out.println(year + " - не високосный год");
            }

        } catch (InvalidYearException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}