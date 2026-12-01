package com.group8.studentmanagement.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class QueryStrings {

    private QueryStrings() {
    }

    public static String build(Map<String, ?> params) {
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, ?> entry : params.entrySet()) {
            Object value = entry.getValue();
            if (value == null || value.toString().isBlank()) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8))
              .append('=')
              .append(URLEncoder.encode(value.toString(), StandardCharsets.UTF_8));
        }
        return sb.toString();
    }
}
