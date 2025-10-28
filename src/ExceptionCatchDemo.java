public class ExceptionCatchDemo {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        for (int i = 0; i < 5; i++) {
            try {
                System.out.println("a[" + i + "] / " + i + " = " + (a[i] / i));
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("捕获到数组下标越界异常！");
            } catch (ArithmeticException e) {
                System.out.println("捕获到除数为零异常！");
            } finally {
                System.out.println("  finally i = " + i);
            }
        }
    }
}
