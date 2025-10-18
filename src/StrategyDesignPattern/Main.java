package StrategyDesignPattern;

import StrategyDesignPattern.src.strategy.PaymentService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();

        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.print("Enter payment method (creditcard / paypal): ");
            String method = scanner.nextLine();

            System.out.print("Enter amount to pay: ");
            int amount = scanner.nextInt();
            scanner.nextLine();
            service.pay(method, amount);
        }

    }
}

