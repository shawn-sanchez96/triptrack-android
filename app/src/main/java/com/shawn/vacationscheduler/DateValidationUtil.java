package com.shawn.vacationscheduler;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateValidationUtil {

    public static boolean isValidDate(String date) {
        SimpleDateFormat dateFormat =
                new SimpleDateFormat("MM/dd/yyyy", Locale.US);
        dateFormat.setLenient(false);

        try {
            Date parsedDate = dateFormat.parse(date);
            return parsedDate != null &&
                    date.equals(dateFormat.format(parsedDate));
        } catch (ParseException e) {
            return false;
        }
    }
}