
package com.example.demo3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo3.model.Role;
import com.example.demo3.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByRole(Role role);

    List<User> findByDepartment_DepartmentId(Long departmentId);

    boolean existsByEmail(String email);
}
