// This Java program demonstrates the use of a Stack to manage a collection of fruits.
import java.util.Stack;

class Main {
    public static void main(String[] args) {
        // Create a stack of fruits
        Stack<String> fruits = new Stack<>();

        // Add elements to the stack
        fruits.push("Orange");
        fruits.push("Banana");
        fruits.push("Cherry");

        System.out.println("Original Stack: " + fruits);

        // Remove the top element using pop()
        String removedFruit = fruits.pop();
        System.out.println("Popped Element: " + removedFruit);
        System.out.println("Stack After Pop: " + fruits);
    }
}