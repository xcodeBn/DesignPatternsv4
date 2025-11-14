package com.designpatterns.creational.factory;

/**
 * Concrete implementation for Cryptocurrency payments.
 * This is a "Concrete Product" in Factory Method pattern.
 *
 * @author Hassan Bazzoun
 */
public class CryptocurrencyPayment implements Payment {

    private String walletAddress;
    private String cryptoType; // BTC, ETH, etc.

    public CryptocurrencyPayment(String walletAddress, String cryptoType) {
        this.walletAddress = walletAddress;
        this.cryptoType = cryptoType;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("\n--- Processing Cryptocurrency Payment ---");
        System.out.println("Crypto Type: " + cryptoType);
        System.out.println("Wallet Address: " + walletAddress);
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("Converting USD to " + cryptoType + "...");
        double cryptoAmount = convertToCrypto(amount);
        System.out.println("Crypto Amount: " + String.format("%.8f", cryptoAmount) + " " + cryptoType);
        System.out.println("Broadcasting transaction to blockchain...");
        System.out.println("Waiting for confirmations...");
        System.out.println("Payment confirmed on blockchain!");
    }

    @Override
    public void refund(String transactionId, double amount) {
        System.out.println("\n--- Processing Cryptocurrency Refund ---");
        System.out.println("Transaction Hash: " + transactionId);
        System.out.println("Wallet Address: " + walletAddress);
        System.out.println("Refund amount: $" + String.format("%.2f", amount));
        System.out.println("Note: Crypto refunds may take 10-30 minutes for blockchain confirmation");
        System.out.println("Refund transaction initiated!");
    }

    @Override
    public String getPaymentMethod() {
        return "Cryptocurrency (" + cryptoType + ")";
    }

    /**
     * Simulate conversion to cryptocurrency
     */
    private double convertToCrypto(double usdAmount) {
        // Simulated exchange rate
        double rate = cryptoType.equals("BTC") ? 0.000023 : 0.00055;
        return usdAmount * rate;
    }
}
