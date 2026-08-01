package kh.edu.paragoniu.erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kh.edu.paragoniu.erp.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
