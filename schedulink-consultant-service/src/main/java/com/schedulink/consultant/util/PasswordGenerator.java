package com.schedulink.consultant.util;

import java.security.SecureRandom;

public class PasswordGenerator {

    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "@#$%&*!";

    private static final String ALL_CHARACTERS = LOWER + UPPER + NUMBERS + SYMBOLS;

    private static final SecureRandom random = new SecureRandom();

    // 🔹 Generate Strong Password
    public static String generatePassword(int length) {
        if (length < 6) {
            throw new IllegalArgumentException("Password length must be at least 6");
        }

        StringBuilder password = new StringBuilder(length);

        // Ensure at least one character from each category
        password.append(getRandomChar(LOWER));
        password.append(getRandomChar(UPPER));
        password.append(getRandomChar(NUMBERS));
        password.append(getRandomChar(SYMBOLS));

        // Fill remaining length
        for (int i = 4; i < length; i++) {
            password.append(getRandomChar(ALL_CHARACTERS));
        }

        // Shuffle the password
        return shuffleString(password.toString());
    }

    // 🔹 Generate OTP (Only numbers)
    public static String generateOTP(int length) {
        StringBuilder otp = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            otp.append(getRandomChar(NUMBERS));
        }

        return otp.toString();
    }

    // 🔹 Helper: Get random character
    private static char getRandomChar(String input) {
        return input.charAt(random.nextInt(input.length()));
    }

    // 🔹 Helper: Shuffle string
    private static String shuffleString(String input) {
        char[] chars = input.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            int randomIndex = random.nextInt(chars.length);

            // swap
            char temp = chars[i];
            chars[i] = chars[randomIndex];
            chars[randomIndex] = temp;
        }

        return new String(chars);
    }
}