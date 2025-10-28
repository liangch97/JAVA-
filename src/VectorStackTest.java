import java.util.Stack;
import java.util.Vector;

public class VectorStackTest {
    public static void main(String[] args) {
        System.out.println("=== Vector 类测试 ===");
        Vector<Integer> vector = new Vector<>();
        
        vector.add(10);
        vector.add(20);
        vector.add(30);
        System.out.println("Vector 内容: " + vector);
        System.out.println("Vector 大小: " + vector.size());
        System.out.println("第一个元素: " + vector.get(0));
        System.out.println("最后一个元素: " + vector.lastElement());
        
        vector.remove(1);
        System.out.println("删除索引 1 后: " + vector);
        System.out.println("是否包含 30: " + vector.contains(30));
        
        System.out.println("\n=== Stack 类测试 ===");
        Stack<String> stack = new Stack<>();
        
        System.out.println("栈是否为空: " + stack.empty());
        
        stack.push("第一层");
        stack.push("第二层");
        stack.push("第三层");
        System.out.println("入栈后栈内容: " + stack);
        
        System.out.println("栈顶元素 (peek): " + stack.peek());
        System.out.println("栈内容不变: " + stack);
        
        System.out.println("出栈元素: " + stack.pop());
        System.out.println("出栈后栈内容: " + stack);
        
        System.out.println("搜索'第一层'的位置: " + stack.search("第一层"));
        System.out.println("搜索'第二层'的位置: " + stack.search("第二层"));
        
        System.out.println("\n=== 整数栈测试 ===");
        Stack<Integer> intStack = new Stack<>();
        for (int i = 1; i <= 5; i++) {
            intStack.push(i * 10);
            System.out.println("入栈 " + (i * 10) + ", 栈大小: " + intStack.size());
        }
        
        while (!intStack.empty()) {
            System.out.println("出栈: " + intStack.pop());
        }
    }
}
