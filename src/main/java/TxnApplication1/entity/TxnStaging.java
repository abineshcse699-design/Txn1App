package TxnApplication1.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "txn_staging1")
@Data
public class TxnStaging {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String statusCode;
    private String panNumber;
    private Double amount;
}