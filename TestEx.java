import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        System.out.println(calc(input));
    }

    public static String calc(String input) {
        String[] parts = input.split(" ");

        if (parts.length != 3) { throw new RuntimeException("Неверный формат"); }

        int a = Integer.parseInt(parts[0]);
        int b = Integer.parseInt(parts[2]);
        String operation = parts[1];

        if (a > 10 || b > 10 || a < 1 || b < 1) { throw new RuntimeException("Числа должны быть от 1 до 10");}

        int result;

        switch (operation) {
            case "+": result = a + b; break;
            case "-": result = a - b; break;
            case "*": result = a * b; break;
            case "/": result = a / b; break;
            default: throw new RuntimeException("Неверный формат");
        }
        return String.valueOf(result);
    }
}