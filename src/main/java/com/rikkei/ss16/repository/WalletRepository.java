package com.rikkei.ss16.repository;

import com.rikkei.ss16.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {

}
