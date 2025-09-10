import java.util.Stack;

public class PeekExample2 {
    public static void main(String[] args) {
        // Create a stack of integers
        Stack<Integer> stack = new Stack<>();

        // Push elements onto the stack
        stack.push(30);
        stack.push(40);
        stack.push(50);

        // Display the top element without removing it
        System.out.println("Top element using peek(): " + stack.peek());

        // Show the entire stack to prove it remains unchanged
        System.out.println("Current stack: " + stack);
    }
}