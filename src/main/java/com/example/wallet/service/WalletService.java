package com.example.wallet.service;

import com.example.wallet.dto.OperationType;
import com.example.wallet.dto.WalletOperationRequest;
import com.example.wallet.entity.Wallet;
import com.example.wallet.exception.InsufficientFundsException;
import com.example.wallet.exception.WalletNotFoundException;
import com.example.wallet.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional
    public BigDecimal operate(WalletOperationRequest request) {

        Wallet wallet = walletRepository.findByIdForUpdate(request.walletId())
                .orElse(null);

        // 🔹 If wallet does not exist
        if (wallet == null) {

            if (request.operationType() == OperationType.DEPOSIT) {
                wallet = new Wallet();
                wallet.setId(request.walletId());
                wallet.setBalance(request.amount());

                walletRepository.save(wallet);
                return wallet.getBalance();
            }

            // Withdraw on non-existing wallet → 404
            throw new WalletNotFoundException();
        }

        // 🔹 Wallet exists
        switch (request.operationType()) {

            case DEPOSIT ->
                    wallet.setBalance(wallet.getBalance().add(request.amount()));

            case WITHDRAW -> {
                if (wallet.getBalance().compareTo(request.amount()) < 0) {
                    throw new InsufficientFundsException();
                }
                wallet.setBalance(wallet.getBalance().subtract(request.amount()));
            }
        }

        return wallet.getBalance();
    }

    @Transactional(readOnly = true)
    public BigDecimal getBalance(UUID id) {
        return walletRepository.findById(id)
                .orElseThrow(WalletNotFoundException::new)
                .getBalance();
    }
}