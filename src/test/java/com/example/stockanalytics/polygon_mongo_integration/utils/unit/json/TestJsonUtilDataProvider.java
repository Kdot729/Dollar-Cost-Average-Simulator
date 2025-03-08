package com.example.stockanalytics.polygon_mongo_integration.utils.unit.json;

import java.util.function.Supplier;
import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

import com.example.stockanalytics.polygon_mongo_integration.utils.TestDataFileLoader;

public class TestJsonUtilDataProvider
{
    private static final String COIN_TICKER = "COIN";
    private static final String DTE_TICKER = "DTE";

    public static Stream<Arguments> provideJsonNodeUtilTestCasesForArrayResult()
    {
        return Stream.of(
            Arguments.of((Supplier<String>) TestDataFileLoader::getAggregateBarJsonPath),
            Arguments.of((Supplier<String>) TestDataFileLoader::getDividendJsonPath)
        );
    }

    public static Stream<Arguments> provideJsonNodeUtilTestCasesForObjectResult()
    {
        return Stream.of(
            Arguments.of((Supplier<String>) TestDataFileLoader::getTickerDetailJsonPath)
        );
    }

    public static Stream<Arguments> provideJsonNodeUtilTestCasesForTicker()
    {
        return Stream.of(
            Arguments.of((Supplier<String>) TestDataFileLoader::getAggregateBarJsonPath, COIN_TICKER),
            Arguments.of((Supplier<String>) TestDataFileLoader::getDividendJsonPath, DTE_TICKER),
            Arguments.of((Supplier<String>) TestDataFileLoader::getTickerDetailJsonPath, COIN_TICKER)
        );
    }
}
