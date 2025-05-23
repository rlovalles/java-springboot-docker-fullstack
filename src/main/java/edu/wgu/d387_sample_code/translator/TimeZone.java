package edu.wgu.d387_sample_code.translator;

import org.springframework.web.bind.annotation.CrossOrigin;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@CrossOrigin(origins = "http://localhost:4200")
public class TimeZone {

    public static String getTime() {
        ZonedDateTime time = ZonedDateTime.now();
        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");
        ZonedDateTime et = time.withZoneSameInstant(ZoneId.of("America/New_York"));
        ZonedDateTime utc = time.withZoneSameInstant(ZoneId.of("UTC"));
        ZonedDateTime mt = time.withZoneSameInstant(ZoneId.of("America/Denver"));
        String times = et.format(timeFormat) + "ET, " + utc.format(timeFormat) + "UTC, " + mt.format(timeFormat) + "MT";
        return times;
    }
}
