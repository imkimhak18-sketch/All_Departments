package kh.edu.paragoniu.erp.service;

import kh.edu.paragoniu.erp.entity.Department;
import kh.edu.paragoniu.erp.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public void addDepartment(Department department) {
        departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(int id) {
        return departmentRepository.findById(id).orElse(null);
    }

    public void updateDepartment(Integer id, Department department) {
        Department updatingDepartment = getDepartmentById(id);
        if (updatingDepartment != null) {
            updatingDepartment.setName(department.getName());
            updatingDepartment.setHead(department.getHead());
            updatingDepartment.setLocation(department.getLocation());
            departmentRepository.save(updatingDepartment);
        }
    }

    public void deleteDepartment(Integer id) {
        departmentRepository.deleteById(id);
    }
}
