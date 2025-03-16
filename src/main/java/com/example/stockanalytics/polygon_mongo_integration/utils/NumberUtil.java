package com.example.stockanalytics.polygon_mongo_integration.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class NumberUtil
{
    private NumberUtil()
    {
        throw new UnsupportedOperationException("NumberUtil cannot be instantiated");
    }

    public static double roundToTwoDecimalPlaces(double value)
    {
        return BigDecimal.valueOf(value)
                         .setScale(2, RoundingMode.HALF_UP)
                         .doubleValue();
    }
}
