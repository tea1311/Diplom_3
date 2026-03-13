package data;

import java.util.UUID;

public class TestData {
    public static final String USER_NAME = "Юзер";
    public static final String VALID_PASSWORD = "pass1234";
    public static final String INVALID_PASSWORD = "1234";

    public static String generateEmail() {
        String randomPart = UUID.randomUUID().toString().substring(0,6);
        String email = "test" + randomPart + "@yandex.ru";
        return email;
    }
    public static TestUser generateUser() {
        return new TestUser(
                generateEmail(),
                VALID_PASSWORD,
                USER_NAME
        );
    }
    public static TestUser generateUserWithInvalidPassword() {
        return new TestUser(
                generateEmail(),
                INVALID_PASSWORD,
                USER_NAME
        );
    }
}
