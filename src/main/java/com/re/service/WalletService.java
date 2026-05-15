package com.re.service;

import com.re.entity.Wallet;
import com.re.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class WalletService {
    private WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        Wallet walletA = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Ví A"));
        walletA.setBalance(walletA.getBalance() - amount.doubleValue());
        walletRepository.save(walletA);

        // Giả lập lỗi
        if(true) throw new RuntimeException("Lỗi giả lập: Hệ thống bị gián đoạn giữa chừng!");

        Wallet walletB = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Ví B"));
        walletB.setBalance(walletB.getBalance() + amount.doubleValue());
        walletRepository.save(walletB);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("SYSTEM LOG: " + message);
    }
}
