package com.example.stockanalytics.polygon_mongo_integration.utils;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;

public class DateUtil
{
    private static final ZoneId UTC_ZONE_ID = ZoneId.of("UTC");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static String getCurrentDate()
    {
        LocalDate currentDate = LocalDate.now(UTC_ZONE_ID);
        return currentDate.format(DATE_FORMATTER);
    }

    public static String formatDateWithTimezoneToDate(String formattedDateWithTimezone)
    {
        if (formattedDateWithTimezone == null)
        {
            return "2025-01-27";
        }

        try
        {
            DateTimeFormatter customDateWithTimezoneFormatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy");
            LocalDate date = LocalDate.parse(formattedDateWithTimezone, customDateWithTimezoneFormatter);
            return date.format(DATE_FORMATTER);
        }

        catch (DateTimeParseException error)
        {
            error.printStackTrace();
            return "2025-01-27";
        }
    }

    public static Date parseListDate(String listDateString)
    {
        if (listDateString != null && !listDateString.isEmpty())
        {
            try
            {
                LocalDate localDate = LocalDate.parse(listDateString, DATE_FORMATTER);

                return Date.from(localDate.atStartOfDay(UTC_ZONE_ID).toInstant());
            }

            catch (Exception error)
            {
                error.printStackTrace();
            }
        }

        return null;
    }
}