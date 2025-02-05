package com.example.stockanalytics.polygon_mongo_integration.utils.unit.date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;
import java.util.Date;

import org.junit.jupiter.api.Test;

import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;

public class DateParsingTest
{
    @Test
    void testParseListDateWithValidDate()
    {
        // Arrange
        String validDateString = "2025-01-27";

        // Act
        Date result = DateUtil.parseListDate(validDateString);
        LocalDate expectedLocalDate = LocalDate.parse(validDateString, DateUtil.DATE_FORMATTER);
        Date expectedDate = DateUtil.convertLocalDateToDate(expectedLocalDate);

        // Assert
        assertNotNull(result);
        assertEquals(expectedDate, result);
    }

    @Test
    void testParseListDateWithInvalidDate()
    {
        // Act
        Date result = DateUtil.parseListDate("Invalid Date");

        // Assert
        assertNull(result);
    }

    @Test
    void testParseListDateWithNullInput()
    {
        // Act
        Date result = DateUtil.parseListDate(null);

        // Assert
        assertNull(result);
    }

    @Test
    void testParseListDateWithEmptyString()
    {
        // Act
        Date result = DateUtil.parseListDate("");

        // Assert
        assertNull(result);
    }
}
