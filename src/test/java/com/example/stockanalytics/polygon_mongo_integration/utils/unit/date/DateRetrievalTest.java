package com.example.stockanalytics.polygon_mongo_integration.utils.unit.date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;

public class DateRetrievalTest
{
    @Test
    void testGetCurrentDateReturnsToday()
    {
        // Act
        String resultDate = DateUtil.getCurrentDate();
        String expectedDate = LocalDate.now(DateUtil.UTC_ZONE_ID).format(DateUtil.DATE_FORMATTER);

        // Assert
        assertNotNull(resultDate);
        assertEquals(expectedDate, resultDate);
    }
}
