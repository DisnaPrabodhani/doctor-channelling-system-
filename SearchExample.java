import java.util.Stack;

class SearchExample {
    public static void main(String[] args) {
        Stack<String> languages = new Stack<>();

        languages.push("Python");
        languages.push("Java");
        languages.push("C++");
        languages.push("JavaScript");

        System.out.println("Stack: " + languages);

        // Search for "Java" in the stack
        int position = languages.search("JavaScript");

        if (position != -1) {
            System.out.println("JavaScript found at position (from top): " + position);
        } else {
            System.out.println("JavaScript not found in the stack.");
        }
    }
}