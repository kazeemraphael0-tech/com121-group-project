package com.group8.studentmanagement.controller;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class QueryStringsTest {

    @Test
    void skipsBlankAndNullValuesAndEncodesTheRest() {
        Map<String, Object> params = new LinkedHashMap<>();
        params.put("q", "a b&c");
        params.put("level", null);
        params.put("departmentId", " ");
        params.put("page", 2);
        assertEquals("q=a+b%26c&page=2", QueryStrings.build(params));
    }
}
