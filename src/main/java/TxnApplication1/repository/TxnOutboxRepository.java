package TxnApplication1.repository;

import TxnApplication1.entity.TxnOutbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TxnOutboxRepository extends JpaRepository<TxnOutbox, Long> {

    List<TxnOutbox> findByOutboxStatus(String status);

}