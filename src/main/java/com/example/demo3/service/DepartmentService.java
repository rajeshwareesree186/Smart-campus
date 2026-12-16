
package com.example.demo3.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo3.model.Department;
import com.example.demo3.repository.AssetRepository;
import com.example.demo3.repository.DepartmentRepository;
import com.example.demo3.repository.UserRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    private final AssetRepository assetRepository;

    public DepartmentService(DepartmentRepository departmentRepository,
                             UserRepository userRepository,
                             AssetRepository assetRepository) {
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
        this.assetRepository = assetRepository;
    }

    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    public Department updateDepartment(Long id, Department department) {
        Department existing = getDepartmentById(id);

        existing.setDepartmentName(department.getDepartmentName());
        existing.setBuilding(department.getBuilding());
        existing.setFloor(department.getFloor());

        return departmentRepository.save(existing);
    }

    public String deleteDepartment(Long id) {
        Department department = getDepartmentById(id);

        departmentRepository.delete(department);

        return "Department deleted successfully";
    }
}
