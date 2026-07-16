package utils;

import java.time.Instant;

/**
 * Generates unique test data on the fly - critical for tests like "Signup" and
 * "Create BU" that fail the SECOND time you run them if you reuse the same
 * email/business name (the app correctly blocks duplicates).
 *
 * Using timestamps keeps each test run's data unique and traceable.
 */
public class TestDataGenerator {

    public static String uniqueEmail() {
        long timestamp = Instant.now().toEpochMilli();
        return "qa.test." + timestamp + "@mailinator.com";
        // Tip: mailinator.com gives disposable inboxes you can actually check in a browser,
        // useful if signup requires email verification.
    }

    public static String uniqueBusinessName(String prefix) {
        long timestamp = Instant.now().toEpochMilli();
        return prefix + "_" + timestamp;
    }

    public static String randomPassword() {
        return "QaTest@" + Instant.now().toEpochMilli();
    }
}
