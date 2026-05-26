package com.contactmanager.util;

public class ValidationUtil {

    public static boolean isValidName(String name) {
        return name != null && name.length() >= 2;
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.length() == 10;
    }
}