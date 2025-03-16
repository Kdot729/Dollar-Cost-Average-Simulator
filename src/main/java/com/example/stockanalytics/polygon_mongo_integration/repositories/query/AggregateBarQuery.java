package com.example.stockanalytics.polygon_mongo_integration.repositories.query;

import java.util.Date;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;
import com.example.stockanalytics.polygon_mongo_integration.dto.DcaDTO;

@Repository
public interface AggregateBarQuery extends MongoRepository<AggregateBarDocument, String>
{
    @Query(value = "{ 'ticker': { $regex: ?0 }, 'date': { $gte: ?1, $lte: ?2 } }", 
    fields = "{ 'closingPrice': 1, 'date': 1, 'highPrice': 1, 'lowPrice': 1 }")
    List<DcaDTO> findByTickerAndDateRange(String ticker, Date startDate, Date endDate);
}
