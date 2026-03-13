package auca.ac.rw.canteenFlow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import auca.ac.rw.canteenFlow.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserId(Long userId);
}
