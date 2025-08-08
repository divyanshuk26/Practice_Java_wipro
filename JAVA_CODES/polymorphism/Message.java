package polymorphism;

public class Message {
    public static void main(String[] args) {
        EmailSender email = new EmailSender();
        SMSSender sms = new SMSSender();  

        email.sendMessage(); 
        sms.sendMessage();    
    }
}

