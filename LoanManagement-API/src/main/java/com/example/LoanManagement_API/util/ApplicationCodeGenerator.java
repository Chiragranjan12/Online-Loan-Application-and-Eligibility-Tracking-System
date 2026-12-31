package com.example.LoanManagement_API.util;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class ApplicationCodeGenerator {

    /** Example: LN-20260115-9F3A1C2B */
    public String generate() {
        String date = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        String random = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "LN-" + date + "-" + random;
    }
}
