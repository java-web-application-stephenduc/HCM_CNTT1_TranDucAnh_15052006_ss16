package com.rikkei.ss16.service;

import com.rikkei.ss16.entity.Wallet;
import com.rikkei.ss16.repository.WalletRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {
    @Autowired
    private WalletRepository walletRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount){
        Wallet fromWallet = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found: " + fromWalletId));

        Wallet toWallet = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found: " + toWalletId));

        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));

        walletRepository.save(fromWallet);


//        if(true){
//            throw new RuntimeException("Simulated exception to test transaction rollback");
//        }

        toWallet.setBalance(toWallet.getBalance().add(amount));

        walletRepository.save(toWallet);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message){
        System.out.println(message);
    }
}
