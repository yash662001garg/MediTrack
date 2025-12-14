
package com.yash.meditrack.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import com.yash.meditrack.constants.Constants;

public class DateUtil {

    private static final DateTimeFormatter DATE_TIME_FMT =
            DateTimeFormatter.ofPattern(Constants.DATE_TIME_FORMAT);

    public static LocalDateTime parseDateTime(String input) {
        return LocalDateTime.parse(input, DATE_TIME_FMT);
    }

    public static String formatDateTime(LocalDateTime dt) {
        return dt.format(DATE_TIME_FMT);
    }
}
