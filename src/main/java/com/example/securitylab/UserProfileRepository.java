package com.example.securitylab;

import java.util.HashMap;
import java.util.Map;

public class UserProfileRepository {

    private static final Map<String, String> EMAILS = new HashMap<>();

    static {
        EMAILS.put("alice", "alice@test.com");
        EMAILS.put("bob", "bob@test.com");
    }

    public static String getEmail(String userId) {
        return EMAILS.get(userId);
    }

    public static void updateEmail(String userId, String newEmail) {
        EMAILS.put(userId, newEmail);
    }

    public static void resetEmail(String userId) {
        if ("alice".equals(userId)) {
            EMAILS.put("alice", "alice@test.com");
        } else if ("bob".equals(userId)) {
            EMAILS.put("bob", "bob@test.com");
        }
    }
}