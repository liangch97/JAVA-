import java.util.Arrays;

class IntStack {
    private int[] elements;
    private int size;

    public IntStack() {
        this(10);
    }

    public IntStack(int capacity) {
        elements = new int[capacity];
    }

    public void push(int value) {
        ensureCapacity(size + 1);
        elements[size++] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("堆栈为空，无法出栈");
        }
        int value = elements[--size];
        elements[size] = 0;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("堆栈为空，无法查看栈顶元素");
        }
        return elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= elements.length) {
            return;
        }
        int newCapacity = Math.max(elements.length * 2, minCapacity);
        elements = Arrays.copyOf(elements, newCapacity);
    }

    @Override
    public String toString() {
        int[] active = Arrays.copyOf(elements, size);
        return Arrays.toString(active);
    }
}

public class CustomStackTest {
    public static void main(String[] args) {
        IntStack stack = new IntStack(3);
        System.out.println("初始是否为空: " + stack.isEmpty());

        for (int i = 1; i <= 5; i++) {
            stack.push(i);
            System.out.println("入栈 " + i + " 后栈内容: " + stack);
        }

        System.out.println("栈顶元素: " + stack.peek());
        while (!stack.isEmpty()) {
            System.out.println("出栈元素: " + stack.pop() + ", 剩余元素: " + stack);
        }

        System.out.println("最终栈大小: " + stack.size());
    }
}
