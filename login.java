import java.util.Scanner; // Required for reading user input

public class Main {
    public static void main(String[] args) {
        // 1. Variables and Output
        String greeting = "Welcome to Java!";
        System.out.println(greeting);

        // 2. Handling User Input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // 3. Conditional Logic (If/Else)
        if (age >= 18) {
            System.out.println("Hello " + name + ", you are an adult.");
        } else {
            System.out.println("Hello " + name + ", you are a minor.");
        }

        // 4. For Loop Execution
        System.out.println("\nCounting from 1 to 3:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Count: " + i);
        }

        // Always close the scanner to prevent memory leaks
        scanner.close();
    }
}
