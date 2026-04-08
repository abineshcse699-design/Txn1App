package TxnApplication1.mongo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
@Document(collection = "txn_collection")
@JsonIgnoreProperties(ignoreUnknown = true)
public class TxnDocument {

    @Id
    private String id;   // Mongo _id

    @Indexed
    private Long txnId;  // business id

    private String statusCode;
    private Double amount;

    @Indexed(expireAfterSeconds = 86400)
    private Date createdAt = new Date();

    // ✅ FIX: map JSON "id" → txnId FIELD (not setter)
    @JsonProperty("id")
    public void setTxnIdFromJson(Long id) {
        this.txnId = id;
    }

    // getters & setters (unchanged)
}