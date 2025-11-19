import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1, num2, result = 0;
        String operator;

        System.out.println("=== Java 小型計算器 ===");

        System.out.print("輸入第一個數字: ");
        num1 = scanner.nextDouble();

        System.out.print("輸入運算符 (+, -, *, /): ");
        operator = scanner.next();

        System.out.print("輸入第二個數字: ");
        num2 = scanner.nextDouble();

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("錯誤：除以零");
                    return;
                }
                break;
            default:
                System.out.println("錯誤：無效運算符");
                return;
        }

        System.out.println("結果: " + result);
        scanner.close();
    }
}
