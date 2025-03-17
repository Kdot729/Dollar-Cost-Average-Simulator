package com.example.stockanalytics.polygon_mongo_integration.repositories.query;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;
import com.example.stockanalytics.polygon_mongo_integration.dto.LatestDateDTO;
import com.example.stockanalytics.polygon_mongo_integration.repositories.CollectionRepository;
import com.example.stockanalytics.polygon_mongo_integration.repositories.TickerCriteria;

@Service
public class LatestDateQuery
{
    private final MongoTemplate mongoTemplate;
    private ListedDateQuery listedDateQuery;

    public LatestDateQuery(
        MongoTemplate mongoTemplate,
        ListedDateQuery listedDateQuery
    )
    {
        this.mongoTemplate = mongoTemplate;
        this.listedDateQuery = listedDateQuery;
    }

    public String getLatestIsoDate(String ticker)
    {
        String collectionName = CollectionRepository.getCollectionName(AggregateBarDocument.class);

        if (collectionName == null)
        {
            System.out.println("No collection name found for the model.");
            return null;
        }

        Aggregation aggregation = Aggregation.newAggregation(
                Aggregation.match(TickerCriteria.createTickerCriteria(ticker)),
                Aggregation.sort(Sort.by(Sort.Order.desc("date"))),
                Aggregation.limit(1)
        );

        AggregationResults<LatestDateDTO> results = mongoTemplate.aggregate(aggregation, collectionName, LatestDateDTO.class);
        List<LatestDateDTO> mappedResults = results.getMappedResults();

        if (mappedResults == null || mappedResults.isEmpty())
        {
            return listedDateQuery.getListingDate(ticker);
        }

        LatestDateDTO latestDocument = mappedResults.get(0);

        return latestDocument != null ? latestDocument.getDate() : null;
    }
}
