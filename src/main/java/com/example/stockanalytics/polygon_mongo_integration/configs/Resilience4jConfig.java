package com.example.stockanalytics.polygon_mongo_integration.configs;

import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.ratelimiter.RateLimiterConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class Resilience4jConfig
{
    @Bean
    public RateLimiter polygonRateLimiter()
    {
        RateLimiterConfig config = RateLimiterConfig.custom()
            .limitForPeriod(4)
            .limitRefreshPeriod(Duration.ofMinutes(1))
            .timeoutDuration(Duration.ofMinutes(1))
            .build();

        return RateLimiter.of("polygonApiLimiter", config);
    }
}
