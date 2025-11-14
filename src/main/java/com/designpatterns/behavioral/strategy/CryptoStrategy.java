package com.designpatterns.behavioral.strategy;

/**
 * Concrete Strategy - implements cryptocurrency payment processing.
 *
 * @author Hassan Bazzoun
 */
public class CryptoStrategy implements PaymentStrategy {

    private String walletAddress;
    private String cryptoType;
    private String privateKey;

    /**
     * Constructor to initialize cryptocurrency payment details.
     *
     * @param walletAddress the cryptocurrency wallet address
     * @param cryptoType the type of cryptocurrency (BTC, ETH, etc.)
     * @param privateKey the private key for the wallet
     */
    public CryptoStrategy(String walletAddress, String cryptoType, String privateKey) {
        this.walletAddress = walletAddress;
        this.cryptoType = cryptoType;
        this.privateKey = privateKey;
    }

    @Override
    public void pay(double amount) {
        if (validate()) {
            System.out.println("Processing Cryptocurrency Payment...");
            System.out.println("Amount: $" + amount);
            System.out.println("Crypto Type: " + cryptoType);
            System.out.println("Wallet Address: " + walletAddress.substring(0, 10) + "..."
                             + walletAddress.substring(walletAddress.length() - 10));
            System.out.println("Connecting to blockchain network...");
            System.out.println("Transaction broadcasting...");
            System.out.println("Waiting for confirmations...");
            System.out.println("Payment successful via " + cryptoType + "!");
        } else {
            System.out.println("Cryptocurrency payment validation failed!");
        }
    }

    @Override
    public boolean validate() {
        // Simple validation logic
        if (walletAddress == null || walletAddress.length() < 26) {
            System.out.println("Invalid wallet address!");
            return false;
        }
        if (cryptoType == null || cryptoType.isEmpty()) {
            System.out.println("Invalid crypto type!");
            return false;
        }
        if (privateKey == null || privateKey.length() < 64) {
            System.out.println("Invalid private key!");
            return false;
        }
        return true;
    }

    @Override
    public String getStrategyName() {
        return "Cryptocurrency (" + cryptoType + ")";
    }
}
