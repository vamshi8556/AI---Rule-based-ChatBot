import java.util.Scanner;

public class AIChatbot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🤖 AI Chatbot");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {
            System.out.print("You: ");
            String userInput = scanner.nextLine().toLowerCase();

            if (userInput.equals("hello") || userInput.equals("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            } 
            else if (userInput.equals("how are you")) {
                System.out.println("Bot: I'm doing great! Thanks for asking.");
            } 
            else if (userInput.equals("what is your name")) {
                System.out.println("Bot: I am a Rule-Based AI Chatbot.");
            } 
            else if (userInput.equals("bye") || userInput.equals("exit") || userInput.equals("quit")) {
                System.out.println("Bot: Goodbye! Have a great day.");
                break;
            } 
            else {
                System.out.println("Bot: Sorry, I don't understand that.");
            }
        }

        scanner.close();
    }
}
