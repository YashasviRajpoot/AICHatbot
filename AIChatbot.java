import java.util.Scanner;

public class AIChatbot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== CodeAlpha AI Chatbot ===");
        System.out.println("Hello! I am your AI Assistant. Type 'exit' to stop talking.");

        while (true) {
            System.out.print("\nYou: ");
            String userInput = scanner.nextLine().toLowerCase().trim();

            if (userInput.equals("exit")) {
                System.out.println("Bot: Goodbye! Have a great day ahead.");
                break;
            }

            if (userInput.contains("hello") || userInput.contains("hi")) {
                System.out.println("Bot: Hello! How can I help you today?");
            } else if (userInput.contains("your name") || userInput.contains("who are you")) {
                System.out.println("Bot: I am a smart Java-based chatbot created for CodeAlpha.");
            } else if (userInput.contains("how are you")) {
                System.out.println("Bot: I am just a bunch of code, but I am doing fantastic! How about you?");
            } else if (userInput.contains("java")) {
                System.out.println("Bot: Java is a robust, object-oriented programming language used worldwide!");
            } else {
                System.out.println("Bot: Interesting! Tell me more about it or ask something else.");
            }
        }
        scanner.close();
    }
}
