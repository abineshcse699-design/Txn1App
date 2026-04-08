package TxnApplication1.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="txn_outbox1")
@Data
public class TxnOutbox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String eventType;

    @Lob
    private String payload;
    private String outboxStatus;
}
