
interface MessageService {
    void sendMessage(String message);
}

class EmailService implements MessageService {

    @Override
    public void sendMessage(String message) {
        System.out.println("Email sent: " + message);
    }
}


class SMSService implements MessageService {

    @Override
    public void sendMessage(String message) {
        System.out.println("SMS sent: " + message);
    }
}


class WhatsAppService implements MessageService {

    @Override
    public void sendMessage(String message) {
        System.out.println("WhatsApp message sent: " + message);
    }
}


class Notification {

    private MessageService messageService;

    
    public Notification(MessageService messageService) {
        this.messageService = messageService;
    }

    public void notifyUser(String message) {
        messageService.sendMessage(message);
    }
}


public class DependencyInversionFullExample {

    public static void main(String[] args) {

        
        MessageService emailService = new EmailService();
        Notification emailNotification = new Notification(emailService);
        emailNotification.notifyUser("Hello via Email!");

        
        MessageService smsService = new SMSService();
        Notification smsNotification = new Notification(smsService);
        smsNotification.notifyUser("Hello via SMS!");
        
        MessageService whatsappService = new WhatsAppService();
        Notification whatsappNotification = new Notification(whatsappService);
        whatsappNotification.notifyUser("Hello via WhatsApp!");
    }
}
