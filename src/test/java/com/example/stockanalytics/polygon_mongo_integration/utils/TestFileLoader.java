package com.example.stockanalytics.polygon_mongo_integration.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TestFileLoader
{
    public static String loadTestData(String filePath)
    {
        try
        {
            return new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);
        }
        catch (IOException error)
        {
            throw new RuntimeException("Failed to load test data: " + filePath, error);
        }
    }
}
