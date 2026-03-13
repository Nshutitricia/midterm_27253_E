package auca.ac.rw.canteenFlow.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import auca.ac.rw.canteenFlow.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByStudentId(String studentId);

    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u WHERE LOWER(u.location.parent.parent.parent.parent.name) = LOWER(:provinceName)")
    List<User> findUsersByProvinceName(@Param("provinceName") String provinceName);

    @Query("SELECT u FROM User u WHERE LOWER(u.location.parent.parent.parent.parent.code) = LOWER(:provinceCode)")
    List<User> findUsersByProvinceCode(@Param("provinceCode") String provinceCode);
}