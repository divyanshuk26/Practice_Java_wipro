package classob;

import java.util.Scanner;

public class chatBot {
    void chat(String message) {
        message = message.toLowerCase();

        if (message.equals("hi") || message.equals("hello")) {
            System.out.println("Chatbot: Hello");
        } else if (message.equals("how are you")) {
            System.out.println("Chatbot: I am fine");
        } else if (message.equals("bye")) {
            System.out.println("Chatbot: Goodbye");
        }
    }

    // main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        chatBot bot = new chatBot();

        System.out.print("You: ");
        String userInput = sc.nextLine();

        bot.chat(userInput);

        sc.close();
    }
}

