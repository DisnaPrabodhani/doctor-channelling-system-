import java.util.Stack;

public class IsEmptyExample {
    public static void main(String[] args) {
        // create a stack of integers
        Stack<Integer> stack = new Stack<>();

        System.out.println("Is the stack empty? " + stack.isEmpty()); // true
        stack.push(10);
        System.out.println("Is the stack empty after push? " + stack.isEmpty()); // false
    }
}