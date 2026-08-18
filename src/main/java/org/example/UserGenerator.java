package org.example;

import java.util.UUID;

public class UserGenerator {

    public static User randomUser() {
        String randomEmail = UUID.randomUUID().toString() + "@test.com";
        return new User(randomEmail, "password123", "Test User");
    }

    public static User userWithoutEmail() {
        return new User(null, "password123", "Test User");
    }

    public static User userWithoutPassword() {
        return new User(UUID.randomUUID().toString() + "@test.com", null, "Test User");
    }

    public static User userWithoutName() {
        return new User(UUID.randomUUID().toString() + "@test.com", "password123", null);
    }
}
