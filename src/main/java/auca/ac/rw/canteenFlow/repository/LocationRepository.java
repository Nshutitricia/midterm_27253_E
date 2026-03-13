package auca.ac.rw.canteenFlow.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import auca.ac.rw.canteenFlow.model.Location;

@Repository
public interface LocationRepository extends JpaRepository<Location, UUID> {
    
    @Query("SELECT l FROM Location l WHERE l.name = :name AND l.type = 'PROVINCE'")
    Location findProvinceByName(@Param("name") String name);
}