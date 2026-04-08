package TxnApplication1.service;

//package TxnApplication.service;

import org.bson.Document;
import org.springframework.data.mongodb.core.*;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TxnQueryService {

    private final MongoTemplate mongoTemplate;

    public TxnQueryService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public List<Document> report() {

        Aggregation agg = Aggregation.newAggregation(
                Aggregation.group("statusCode").count().as("total")
        );

        return mongoTemplate.aggregate(agg, "txn_collection", Document.class)
                .getMappedResults();
    }
}