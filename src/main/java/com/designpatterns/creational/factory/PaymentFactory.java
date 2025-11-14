package com.designpatterns.creational.factory;

/**
 * Payment Factory - creates different types of payment objects.
 * This is the "Factory" in Factory Method pattern.
 *
 * The key benefit: The client doesn't need to know which concrete class to instantiate.
 * They just specify the type, and the factory handles object creation.
 *
 * @author Hassan Bazzoun
 */
public class PaymentFactory {

    /**
     * Factory method to create payment objects based on payment type.
     * This is where the magic happens - we determine which concrete class to create.
     *
     * @param paymentType the type of payment (CREDIT_CARD, PAYPAL, CRYPTO)
     * @param credentials payment credentials (format varies by type)
     * @return Payment object of the appropriate type
     * @throws IllegalArgumentException if payment type is not supported
     */
    public static Payment createPayment(PaymentType paymentType, String... credentials) {
        switch (paymentType) {
            case CREDIT_CARD:
                // credentials: cardNumber, cardHolderName, cvv, expiryDate
                if (credentials.length < 4) {
                    throw new IllegalArgumentException("Credit card requires: cardNumber, cardHolderName, cvv, expiryDate");
                }
                return new CreditCardPayment(credentials[0], credentials[1], credentials[2], credentials[3]);

            case PAYPAL:
                // credentials: email, password
                if (credentials.length < 2) {
                    throw new IllegalArgumentException("PayPal requires: email, password");
                }
                return new PayPalPayment(credentials[0], credentials[1]);

            case CRYPTOCURRENCY:
                // credentials: walletAddress, cryptoType
                if (credentials.length < 2) {
                    throw new IllegalArgumentException("Cryptocurrency requires: walletAddress, cryptoType");
                }
                return new CryptocurrencyPayment(credentials[0], credentials[1]);

            default:
                throw new IllegalArgumentException("Unsupported payment type: " + paymentType);
        }
    }

    /**
     * Convenience method with better type safety for Credit Card
     */
    public static Payment createCreditCardPayment(String cardNumber, String cardHolderName,
                                                   String cvv, String expiryDate) {
        return new CreditCardPayment(cardNumber, cardHolderName, cvv, expiryDate);
    }

    /**
     * Convenience method with better type safety for PayPal
     */
    public static Payment createPayPalPayment(String email, String password) {
        return new PayPalPayment(email, password);
    }

    /**
     * Convenience method with better type safety for Cryptocurrency
     */
    public static Payment createCryptoPayment(String walletAddress, String cryptoType) {
        return new CryptocurrencyPayment(walletAddress, cryptoType);
    }

    /**
     * Enum to define supported payment types
     * This makes it easier to add new payment methods in the future
     */
    public enum PaymentType {
        CREDIT_CARD,
        PAYPAL,
        CRYPTOCURRENCY
    }
}
