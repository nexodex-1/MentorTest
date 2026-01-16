import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        System.out.println(calc(input));
    }

    public static String calc(String input) {
        String[] parts = input.trim().split("\\s+");
        if (input == null || input.trim().isEmpty()) { throw new RuntimeException("Введите выражение"); }
        if (parts.length != 3) { throw new RuntimeException("Формат должен быть: a + b"); }

        int a, b;

        try {
            a = Integer.parseInt(parts[0]);
            b = Integer.parseInt(parts[2]);
        } catch (NumberFormatException e) { throw new RuntimeException("Можно вводить только целые числа"); }
        String operation = parts[1];

        final int MIN = 1;
        final int MAX = 10;
        if (a > MAX || b > MAX || a < MIN || b < MIN) { throw new RuntimeException("Числа должны быть от " + MIN + " до " + MAX);}
        int result;

        switch (operation) {
            case "+": result = a + b; break;
            case "-": result = a - b; break;
            case "*": result = a * b; break;
            case "/": result = a / b; break;
            default: throw new RuntimeException("Недопустимая операция: " + operation + ". Используйте + - * /");
        }
        return String.valueOf(result);
    }
}