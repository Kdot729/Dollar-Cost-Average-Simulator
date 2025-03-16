package com.example.stockanalytics.polygon_mongo_integration.utils;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;

public final class DateUtil
{
    private DateUtil()
    {
        throw new UnsupportedOperationException("DateUtil cannot be instantiated");
    }

    public static final ZoneId UTC_ZONE_ID = ZoneId.of("UTC");
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final String DEFAULT_DATE = "2025-01-27";

    public static String getCurrentDate()
    {
        LocalDate currentDate = LocalDate.now(UTC_ZONE_ID);
        return currentDate.format(DATE_FORMATTER);
    }

    public static String formatDateWithTimezoneToDate(String formattedDateWithTimezone)
    {
        if (!isValidDateFormatWithTimezone(formattedDateWithTimezone))
        {
            return DEFAULT_DATE;
        }

        try
        {
            DateTimeFormatter customDateWithTimezoneFormatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy");
            LocalDate date = LocalDate.parse(formattedDateWithTimezone, customDateWithTimezoneFormatter);
            return date.format(DATE_FORMATTER);
        }

        catch (DateTimeParseException error)
        {
            return DEFAULT_DATE;
        }
    }

    private static boolean isValidDateFormatWithTimezone(String formattedDateWithTimezone)
    {
        if (formattedDateWithTimezone == null || formattedDateWithTimezone.isEmpty())
        {
            return false;
        }
    
        // Pattern that defines a valid date format with timezone
        String dateRegex = "^[A-Za-z]{3} [A-Za-z]{3} \\d{2} \\d{2}:\\d{2}:\\d{2} [A-Za-z]{3} \\d{4}$";
        
        // Check if the input matches the expected format (Mon Jan 01 12:34:56 UTC 2025)
        return formattedDateWithTimezone.matches(dateRegex);
    }

    public static Date parseListDate(String listDateString)
    {
        if (listDateString != null && !listDateString.isEmpty())
        {
            try
            {
                LocalDate localDate = LocalDate.parse(listDateString, DATE_FORMATTER);

                return convertLocalDateToDate(localDate);
            }

            catch (Exception error)
            {
                return null;
            }
        }

        return null;
    }

    public static Date convertLocalDateToDate(LocalDate localDate)
    {
        return Date.from(localDate.atStartOfDay(UTC_ZONE_ID).toInstant());
    }
}