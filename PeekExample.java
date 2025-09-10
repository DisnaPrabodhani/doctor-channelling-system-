import java.util.Stack;

public class PeekExample {
    public static void main(String[] args) {
        // create a stack of integers
        Stack<Integer> stack = new Stack<>();

        // Push elements onto the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Display the top element without removing it
        System.out.println("Top element using peek(): " + stack.peek());

        // show the entire stack to prove it remains unchanged
        System.out.println("Current stack: " + stack);
    }
}