
interface Payment {
    void pay(double amount);
}


class CreditCardPayment implements Payment {
    public void pay(double amount) { 
        System.out.println("Đang xử lý thanh toán $" + amount + " qua Thẻ Tín Dụng (Credit Card)."); 
    }
}

class PayPalPayment implements Payment {
    public void pay(double amount) { 
        System.out.println("Đang xử lý thanh toán $" + amount + " qua hệ thống PayPal."); 
    }
}

class CashPayment implements Payment {
    public void pay(double amount) { 
        System.out.println("Đang xử lý thanh toán $" + amount + " bằng Tiền mặt (Cash)."); 
    }
}


class PaymentFactory {
    public static Payment createPayment(String type) {
        switch (type.toLowerCase()) {
            case "credit card": return new CreditCardPayment();
            case "paypal": return new PayPalPayment();
            case "cash": return new CashPayment();
            default: throw new IllegalArgumentException("Phương thức thanh toán không hợp lệ.");
        }
    }
}


public class PaymentApp {
    public static void main(String[] args) {
        System.out.println("--- VÍ DỤ THANH TOÁN ---");
        
        Payment p1 = PaymentFactory.createPayment("credit card");
        p1.pay(150.75);

        Payment p2 = PaymentFactory.createPayment("paypal");
        p2.pay(89.00);

        Payment p3 = PaymentFactory.createPayment("cash");
        p3.pay(20.50);
    }
}