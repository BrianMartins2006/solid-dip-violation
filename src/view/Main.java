package view;

import model.EmailSender;
import model.NotificationService;
import model.SMSSender;
import model.WhatsAppSender;

public class Main {

	public static void main(String[] args) {

		String message = "Seu código de acesso é @eac82";
        
        // 1. Decisão: Usar E-mail
         NotificationService notifEmail = new NotificationService(new EmailSender());
         notifEmail.notifyUser(message);
        
        // 2. Decisão: Usar SMS
         NotificationService notifSMS = new NotificationService(new SMSSender());
         notifSMS.notifyUser(message);
        
        // 3. Decisão: Usar WhatsApp
        NotificationService notifWhatsApp = new NotificationService(new WhatsAppSender());
        notifWhatsApp.notifyUser(message);
        
    }
}