package com.issuetracker.util;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class DateTimeUtil {

    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    public static Timestamp toTimestamp(LocalDateTime dateTime) {
        return dateTime == null ? null : Timestamp.valueOf(dateTime);
    }

    public static LocalDateTime fromTimestamp(Timestamp ts) {
        return ts == null ? null : ts.toLocalDateTime();
    }
}
