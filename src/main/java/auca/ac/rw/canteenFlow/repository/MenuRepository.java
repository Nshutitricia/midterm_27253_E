package auca.ac.rw.canteenFlow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import auca.ac.rw.canteenFlow.model.MenuItem;

public interface MenuRepository extends JpaRepository<MenuItem, Long> {
    
}
