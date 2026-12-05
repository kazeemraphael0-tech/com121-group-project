package com.group8.studentmanagement.exception;

/** A duplicate value for one form field, so the controller can show it beside that field. */
public class DuplicateFieldException extends BusinessRuleException {

    private final String field;

    public DuplicateFieldException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
