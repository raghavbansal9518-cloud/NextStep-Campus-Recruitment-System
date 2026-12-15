package com.nextstep.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ValidationUtil {

    public static boolean isNullOrBlank(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        if (isNullOrBlank(email)) return false;
        String s = email.trim();
        int at = s.indexOf('@');
        int dot = s.lastIndexOf('.');
        return at > 0 && dot > at + 1 && dot < s.length() - 1;
    }

    public static boolean isValidUsername(String username) {
        return !isNullOrBlank(username) && username.trim().matches("[A-Za-z0-9_]{3,30}");
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean isValidPhone(String phone) {
        return !isNullOrBlank(phone) && phone.trim().matches("\\d{10}");
    }

    public static boolean isValidCgpa(double cgpa) {
        return cgpa >= 0.0 && cgpa <= 10.0;
    }

    public static boolean isValidBacklogs(int backlogs) {
        return backlogs >= 0;
    }

    public static boolean isValidGraduationYear(int year) {
        return year >= 2020 && year <= 2035;
    }

    public static List<String> parseCommaSeparatedList(String input) {
        if (isNullOrBlank(input)) return Collections.emptyList();
        List<String> list = new ArrayList<>();
        for (String token : input.split(",")) {
            String skill = token.trim();
            if (!skill.isEmpty() && !list.contains(skill)) {
                list.add(skill);
            }
        }
        return list;
    }
}
