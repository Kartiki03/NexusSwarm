package com.nexusswarm.service;

import com.nexusswarm.dto.UserRequest;
import com.nexusswarm.entity.Role;
import com.nexusswarm.entity.User;
import com.nexusswarm.entity.UserStatus;
import com.nexusswarm.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final ActivityService activityService;

    public UserService(UserRepository userRepository, ActivityService activityService) {
        this.userRepository = userRepository;
        this.activityService = activityService;
    }

    public List<User> getAllUsers() {
        return userRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(UserRequest request) {
        if (userRepository.findByEmail(request.getEmail().trim()).isPresent()) {
            throw new IllegalArgumentException("Email already registered: " + request.getEmail());
        }
        Role role = Role.fromString(request.getRole());
        UserStatus status = "INVITED".equalsIgnoreCase(request.getStatus()) ? UserStatus.INVITED : UserStatus.ACTIVE;

        User user = new User(
                request.getName().trim(),
                request.getEmail().trim().toLowerCase(),
                role,
                status
        );
        User saved = userRepository.save(user);
        activityService.log("User <b>" + saved.getName() + "</b> (" + saved.getRole() + ") added/invited", "var(--amber)");
        return saved;
    }

    public User updateUser(Long id, UserRequest request) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));

        existing.setName(request.getName().trim());
        existing.setEmail(request.getEmail().trim().toLowerCase());
        existing.setRole(Role.fromString(request.getRole()));
        existing.setStatus("INVITED".equalsIgnoreCase(request.getStatus()) ? UserStatus.INVITED : UserStatus.ACTIVE);

        User saved = userRepository.save(existing);
        activityService.log("User updated: <b>" + saved.getName() + "</b> (" + saved.getRole() + ")", "var(--cyan)");
        return saved;
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));
        userRepository.delete(user);
        activityService.log("User removed: <b>" + user.getName() + "</b>", "var(--red)");
    }

    public long getActiveStaffCount() {
        return userRepository.countByStatus(UserStatus.ACTIVE);
    }
}
