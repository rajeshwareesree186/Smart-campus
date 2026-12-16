
package com.example.demo3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo3.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
