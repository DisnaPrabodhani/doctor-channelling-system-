public class stack {
    static final int MAX = 1000;
    int top;
    int[] stack = new int[MAX];

    stack() {
        top = -1;
    }

    public static void main(String[] args) {
        stack s = new stack();
        System.out.println("Is stack empty? " + s.isEmpty());
        s.push(10);
        System.out.println("Is stack empty? " + s.isEmpty());
        s.push(20);
        System.out.println("Popped value: " + s.pop());
        System.out.println("Top value after pop: " + s.topValue());
        System.out.println("Is stack empty? " + s.isEmpty());
    }

    boolean isEmpty() {
        return (top < 0);
    }

    void push(int value) {
        if (top >= MAX - 1) {
            System.out.println("Stack overflow");
            return;
        }
        stack[++top] = value;
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow");
            return -1;
        }
        return stack[top--];
    }

    int topValue() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }
}