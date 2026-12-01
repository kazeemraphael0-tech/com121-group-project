package com.group8.studentmanagement.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.security.Principal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@ControllerAdvice
public class GlobalModelAttributes {

    private static final DateTimeFormatter TODAY_FORMAT =
            DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", Locale.ENGLISH);

    private final Clock clock;

    public GlobalModelAttributes(Clock clock) {
        this.clock = clock;
    }

    @ModelAttribute("adminName")
    public String adminName(Principal principal) {
        if (principal == null || principal.getName() == null
                || principal.getName().isBlank()) {
            return "Administrator";
        }
        return principal.getName();
    }

    @ModelAttribute("adminInitials")
    public String adminInitials(Principal principal) {
        String name = adminName(principal);
        return name.length() >= 2
                ? name.substring(0, 2).toUpperCase(Locale.ROOT)
                : name.toUpperCase(Locale.ROOT);
    }

    @ModelAttribute("todayLabel")
    public String todayLabel() {
        return LocalDate.now(clock).format(TODAY_FORMAT);
    }
}
