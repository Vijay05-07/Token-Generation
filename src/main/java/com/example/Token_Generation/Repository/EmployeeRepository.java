package com.example.Token_Generation.Repository;
import com.example.Token_Generation.Entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findById(Long id);

    boolean existsEmployeeByEmail(String email);

    @Query(value = "select * from Employee p where p.emp_status='active'", nativeQuery = true)
    Page<Employee> findByActive(Pageable pageable);
}
