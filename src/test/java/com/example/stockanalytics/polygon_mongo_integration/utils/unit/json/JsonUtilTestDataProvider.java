package com.example.stockanalytics.polygon_mongo_integration.utils.unit.json;

import java.util.function.Supplier;
import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

import com.example.stockanalytics.polygon_mongo_integration.utils.TestDataFileLoader;

public class JsonUtilTestDataProvider
{
    static Stream<Arguments> provideJsonNodeUtilTestCasesForArrayResult()
    {
        return Stream.of(
            Arguments.of((Supplier<String>) TestDataFileLoader::getAggregateBarJsonPath),
            Arguments.of((Supplier<String>) TestDataFileLoader::getDividendJsonPath)
        );
    }

    static Stream<Arguments> provideJsonNodeUtilTestCasesForObjectResult()
    {
        return Stream.of(
            Arguments.of((Supplier<String>) TestDataFileLoader::getTickerDetailJsonPath)
        );
    }
}
