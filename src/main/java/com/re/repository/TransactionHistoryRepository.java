package com.re.repository;

import com.re.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    @Query("SELECT th FROM TransactionHistory th WHERE th.amount > :amount")
    List<TransactionHistory> findByAmountGreaterThan(@Param("amount") Double amount);
}
