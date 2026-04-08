package TxnApplication1.batch;

//package TxnApplication1.batch;

import TxnApplication1.entity.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class SyncProcessor implements ItemProcessor<TxnStaging, TxnOutbox> {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public TxnOutbox process(TxnStaging item) throws Exception {
        TxnOutbox outbox = new TxnOutbox();
        outbox.setEventType("TXN_CREATED");
        outbox.setPayload(mapper.writeValueAsString(item));
        outbox.setOutboxStatus("PENDING");
        return outbox;
    }
}