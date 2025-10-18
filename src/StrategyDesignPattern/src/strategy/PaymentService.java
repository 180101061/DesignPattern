package StrategyDesignPattern.src.strategy;


import java.util.HashMap;
import java.util.Map;

public class PaymentService {
    private final Map<String, PaymentStrategy> strategyMap = new HashMap<>();

    public PaymentService() {
        strategyMap.put("creditcard", new CreditCardPayment("1234-5678-9012-3456"));
        strategyMap.put("paypal", new PayPalPayment("user@example.com"));
    }

    public void pay(String method, int amount) {
        PaymentStrategy strategy = strategyMap.get(method.toLowerCase());
        if (strategy != null) {
            strategy.pay(amount);
        } else {
            System.out.println("Invalid payment method: " + method);
        }
    }
}

