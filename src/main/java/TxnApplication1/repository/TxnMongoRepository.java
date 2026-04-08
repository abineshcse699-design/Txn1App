package TxnApplication1.repository;

import TxnApplication1.mongo.TxnDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TxnMongoRepository extends MongoRepository<TxnDocument, String> {

    List<TxnDocument> findByStatusCode(String statusCode);

}