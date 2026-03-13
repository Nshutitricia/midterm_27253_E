package auca.ac.rw.canteenFlow.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import auca.ac.rw.canteenFlow.model.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, Long> {

    Optional<Wallet> findByUserId(Long userId);
}
