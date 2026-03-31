package com.schedulink.consultant.util;

import java.util.UUID;

public class BookingIdGenerator {

    private BookingIdGenerator() {
        
    }

    public static String generateBookingId() {
        return "CONS-BOOK-" + UUID.randomUUID().toString();
    }
}