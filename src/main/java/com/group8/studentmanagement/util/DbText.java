package com.group8.studentmanagement.util;

public final class DbText {

    private DbText() {
    }

    /** Builds a LIKE pattern that matches the text anywhere, escaping % and _. */
    public static String like(String text) {
        String t = text.trim().replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
        return "%" + t + "%";
    }

    public static String clean(String text) {
        return text == null ? null : text.trim().replaceAll("\\s+", " ");
    }

    public static String blankToNull(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        return text.trim();
    }

    public static Integer toInt(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return Integer.valueOf(text.trim());
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
