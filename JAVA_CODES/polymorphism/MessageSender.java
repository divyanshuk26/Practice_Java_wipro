package polymorphism;

public class MessageSender {
	void sendMessage() {
        System.out.println("Sending a message");
    }
}

class EmailSender extends MessageSender {
    void sendMessage() {
        System.out.println("Sending Email");
        }
}
class SMSSender extends MessageSender {
    void sendMessage() {
        System.out.println("Sending SMS");
        }
}

