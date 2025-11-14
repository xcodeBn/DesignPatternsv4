package com.designpatterns.creational.builder;

/**
 * User class demonstrating Builder pattern with validation.
 * Real-world example: User registration/profile creation.
 *
 * @author Hassan Bazzoun
 */
public class User {

    // Required fields
    private final String username;
    private final String email;

    // Optional fields
    private final String firstName;
    private final String lastName;
    private final int age;
    private final String phone;
    private final String address;
    private final String city;
    private final String country;
    private final boolean emailVerified;
    private final boolean premiumMember;

    private User(Builder builder) {
        this.username = builder.username;
        this.email = builder.email;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.phone = builder.phone;
        this.address = builder.address;
        this.city = builder.city;
        this.country = builder.country;
        this.emailVerified = builder.emailVerified;
        this.premiumMember = builder.premiumMember;
    }

    @Override
    public String toString() {
        return "\n╔═══════════════════════════════════════╗\n" +
               "║          USER PROFILE                 ║\n" +
               "╠═══════════════════════════════════════╣\n" +
               "║ Username: " + String.format("%-28s", username) + "║\n" +
               "║ Email: " + String.format("%-31s", email) + "║\n" +
               (firstName != null ? "║ Name: " + String.format("%-32s", firstName + " " + (lastName != null ? lastName : "")) + "║\n" : "") +
               (age > 0 ? "║ Age: " + String.format("%-33d", age) + "║\n" : "") +
               (phone != null ? "║ Phone: " + String.format("%-31s", phone) + "║\n" : "") +
               (address != null ? "║ Address: " + String.format("%-29s", address) + "║\n" : "") +
               (city != null && country != null ? "║ Location: " + String.format("%-28s", city + ", " + country) + "║\n" : "") +
               "║ Email Verified: " + String.format("%-22s", emailVerified) + "║\n" +
               "║ Premium Member: " + String.format("%-22s", premiumMember) + "║\n" +
               "╚═══════════════════════════════════════╝";
    }

    /**
     * User Builder
     */
    public static class Builder {
        // Required
        private final String username;
        private final String email;

        // Optional
        private String firstName = null;
        private String lastName = null;
        private int age = 0;
        private String phone = null;
        private String address = null;
        private String city = null;
        private String country = null;
        private boolean emailVerified = false;
        private boolean premiumMember = false;

        public Builder(String username, String email) {
            this.username = username;
            this.email = email;
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder country(String country) {
            this.country = country;
            return this;
        }

        public Builder emailVerified(boolean verified) {
            this.emailVerified = verified;
            return this;
        }

        public Builder premiumMember(boolean premium) {
            this.premiumMember = premium;
            return this;
        }

        public User build() {
            // Validation
            if (username == null || username.trim().isEmpty()) {
                throw new IllegalStateException("Username is required");
            }
            if (email == null || !email.contains("@")) {
                throw new IllegalStateException("Valid email is required");
            }
            if (age < 0 || age > 150) {
                throw new IllegalStateException("Invalid age");
            }

            return new User(this);
        }
    }

    // Getters only - immutable object
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public boolean isPremiumMember() { return premiumMember; }
}
