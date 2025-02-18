package com.example.stockanalytics.polygon_mongo_integration.utils;

import org.springframework.data.domain.Sort;

public class IndexDefinition
{
    private final String field;
    private final Sort.Direction direction;

    public IndexDefinition(String field, Sort.Direction direction)
    {
        this.field = field;
        this.direction = direction;
    }

    public String getField()
    {
        return field;
    }

    public Sort.Direction getDirection()
    {
        return direction;
    }
}
