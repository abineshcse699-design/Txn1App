package TxnApplication1.service;

//package TxnApplication.service;

//import TxnApplication.repository.TxnOutboxRepository;
//import TxnApplication.entity.TxnOutbox;
//import TxnApplication.config.KafkaProducerService;
import TxnApplication1.config.KafkaProducerService;
import TxnApplication1.entity.TxnOutbox;
import TxnApplication1.repository.TxnOutboxRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OutboxPublisher {

    private final TxnOutboxRepository repo;
    private final KafkaProducerService producer;

    public OutboxPublisher(TxnOutboxRepository repo, KafkaProducerService producer) {
        this.repo = repo;
        this.producer = producer;
    }

    @Scheduled(fixedDelay = 5000)
    public void publish() {

        List<TxnOutbox> list = repo.findAll();

        for (TxnOutbox txn : list) {
            if ("PENDING".equals(txn.getOutboxStatus())) {

                producer.sendMessage("txn-topic", txn.getPayload());

                txn.setOutboxStatus("SENT");
                repo.save(txn);
            }
        }
    }
}