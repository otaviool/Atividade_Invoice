package model;

public class EmailService {
    public void sendByEmail(String email, String content) {

        System.out.println("Sending invoice to " + email + ":\n" + content);
    }
}
