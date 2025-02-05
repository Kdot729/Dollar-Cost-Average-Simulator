package com.example.stockanalytics.polygon_mongo_integration.utils.unit.date;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;

public class DateFormattingTest
{
    private static final String ASSERT_TRUE_DATE_FORMAT_MESSAGE = "Output should be in yyyy-MM-dd format";

    @Test
    void testFormatDateWithTimezoneWithValidDate()
    {
        // Arrange
        String validDate = "Mon Jan 27 05:00:00 UTC 2025";
        
        // Act
        String formattedDate = DateUtil.formatDateWithTimezoneToDate(validDate);

        // Assert
        assertTrue(matchesDatePattern(formattedDate), ASSERT_TRUE_DATE_FORMAT_MESSAGE);
    }

    @Test
    void testFormatDateWithTimezoneWithInvalidDate()
    {
        // Act
        String result = DateUtil.formatDateWithTimezoneToDate("Invalid Date String");

        // Assert
        assertTrue(matchesDatePattern(result), ASSERT_TRUE_DATE_FORMAT_MESSAGE);
    }

    @Test
    void testFormatDateWithTimezoneWithNonExistentDate()
    {
        // Arrange
        String nonExistentDate = "Mon Jan 32 05:00:00 UTC 2025";

        // Act
        String result = DateUtil.formatDateWithTimezoneToDate(nonExistentDate);

        // Assert
        assertTrue(matchesDatePattern(result), ASSERT_TRUE_DATE_FORMAT_MESSAGE);
    }

    private boolean matchesDatePattern(String formattedDate)
    {
        return formattedDate.matches("\\d{4}-\\d{2}-\\d{2}");
    }
}
