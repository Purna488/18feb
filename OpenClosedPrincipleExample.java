

interface Payment {
    void pay(double amount);
}
class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class PayPalPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using PayPal");
    }
}


class UpiPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

class PaymentProcessor {
    public void processPayment(Payment payment, double amount) {
        payment.pay(amount);
    }
}

public class OpenClosedPrincipleExample {

    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        
        Payment creditCard = new CreditCardPayment();
        Payment paypal = new PayPalPayment();
        Payment upi = new UpiPayment();

    
        processor.processPayment(creditCard, 1000);
        processor.processPayment(paypal, 2000);
        processor.processPayment(upi, 1500);
    }
}
