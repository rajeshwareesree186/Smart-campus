package com.example.demo3.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo3.model.Department;
import com.example.demo3.model.Role;
import com.example.demo3.model.User;
import com.example.demo3.repository.DepartmentRepository;
import com.example.demo3.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;

    public UserService(UserRepository userRepository,
                       DepartmentRepository departmentRepository) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
    }

    public User addUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (user.getDepartment() != null) {
            Long id = user.getDepartment().getDepartmentId();

            Department department = departmentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Department not found"));

            user.setDepartment(department);
        }

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User updateUser(Long id, User user) {

        User existing = getUserById(id);

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setPhone(user.getPhone());
        existing.setRole(user.getRole());

        if (user.getDepartment() != null) {
            Long departmentId = user.getDepartment().getDepartmentId();

            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new RuntimeException("Department not found"));

            existing.setDepartment(department);
        }

        return userRepository.save(existing);
    }

    public String deleteUser(Long id) {
        User user = getUserById(id);

        userRepository.delete(user);

        return "User deleted successfully";
    }

    public List<User> getUsersByRole(Role role) {
        return userRepository.findByRole(role);
    }

    public List<User> getUsersByDepartment(Long departmentId) {
        return userRepository.findByDepartment_DepartmentId(departmentId);
    }
}
