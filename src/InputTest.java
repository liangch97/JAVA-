import java.util.Scanner;

public class InputTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = -1;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("请输入一个非负整数: ");
                String input = scanner.nextLine();

                if (!input.matches("\\d+")) {
                    throw new NumberFormatException("输入包含非数字字符");
                }

                number = Integer.parseInt(input);

                if (number < 0) {
                    System.out.println("错误: 输入的数字不能为负数，请重新输入！");
                    continue;
                }

                validInput = true;

            } catch (NumberFormatException e) {
                System.out.println("错误: 输入格式不正确，请输入有效的非负整数！");
            }
        }

        String numberStr = String.valueOf(number);
        StringBuilder reversed = new StringBuilder(numberStr);
        reversed.reverse();

        System.out.println("原数字: " + number);
        System.out.println("逆序输出: " + reversed.toString());
        System.out.println("逆序数字: " + Integer.parseInt(reversed.toString()));

        scanner.close();
    }
}
