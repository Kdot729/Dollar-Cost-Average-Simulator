package com.example.stockanalytics.polygon_mongo_integration.repositories.query;

import java.util.Optional;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.TickerDetailDocument;
import com.example.stockanalytics.polygon_mongo_integration.dto.ListedDateDTO;
import com.example.stockanalytics.polygon_mongo_integration.repositories.CollectionRepository;
import com.example.stockanalytics.polygon_mongo_integration.repositories.TickerCriteria;

@Service
public class ListedDateQuery
{
    private final MongoTemplate mongoTemplate;

    public ListedDateQuery(
        MongoTemplate mongoTemplate
    )
    {
        this.mongoTemplate = mongoTemplate;
    }

    public String getListingDate(String ticker)
    {
        String collectionName = CollectionRepository.getCollectionName(TickerDetailDocument.class);

        if (collectionName == null)
        {
            System.out.println("No collection name found for the model.");
            return null;
        }

        Query query = new Query(TickerCriteria.createTickerCriteria(ticker));
        query.fields().include("listDate");

        ListedDateDTO listedDateDTO = mongoTemplate.findOne(query, ListedDateDTO.class, collectionName);
        
        return Optional.ofNullable(listedDateDTO)
        .map(dto -> dto.getListDate())
        .orElse(null);
    }
}
