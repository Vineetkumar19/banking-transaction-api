package com.banking.banking_transaction_api.repository;
import java.util.List;
import com.banking.banking_transaction_api.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>{

    Page<Transaction> findByAccountId(Long accountId, Pageable pageable);
    Page<Transaction> findByAccountIdAndType(
            Long accountId,
            String type,
            Pageable pageable
    );

}
