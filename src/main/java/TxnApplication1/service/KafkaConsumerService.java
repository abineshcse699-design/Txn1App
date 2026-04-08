package TxnApplication1.service;

//package TxnApplication1.service;

import TxnApplication1.mongo.TxnDocument;
import TxnApplication1.repository.TxnMongoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final TxnMongoRepository repo;
    private final ObjectMapper mapper = new ObjectMapper();

    public KafkaConsumerService(TxnMongoRepository repo) {
        this.repo = repo;
    }

    @KafkaListener(topics = "txn-topic", groupId = "txn-group")
    public void consume(String message) {
        try {
            TxnDocument doc = mapper.readValue(message, TxnDocument.class);
            repo.save(doc);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}