package com.example.stockanalytics.polygon_mongo_integration;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.integrations.PolygonIntegration;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders.PolygonUrlBuilder;


@SpringBootApplication
public class PolygonMongoIntegrationApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(PolygonMongoIntegrationApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(List<? extends PolygonIntegration<? extends PolygonUrlBuilder, ? extends TickerProvider>> polygonIntegration)
    {
        return args ->
        {
            System.out.println("Finished inserting data");
        };
    }
}