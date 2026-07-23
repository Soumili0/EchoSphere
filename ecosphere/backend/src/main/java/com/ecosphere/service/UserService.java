package com.ecosphere.service;

import com.ecosphere.common.response.PageResponse;
import com.ecosphere.entity.Department;
import com.ecosphere.entity.User;
import com.ecosphere.exception.ConflictException;
import com.ecosphere.exception.ResourceNotFoundException;
import com.ecosphere.repository.DepartmentRepository;
import com.ecosphere.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final FileStorageService fileStorageService;

    @Transactional(readOnly = true)
    public PageResponse<User> searchUsers(String name, User.Role role, Long departmentId, Pageable pageable) {
        Page<User> page = userRepository.search(name, role, departmentId, pageable);
        return PageResponse.of(page);
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .filter(u -> !Boolean.TRUE.equals(u.getDeleted()))
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
    }

    @Transactional
    public User updateUser(Long id, User updatedData) {
        User user = getUserById(id);

        if (updatedData.getFirstName() != null) user.setFirstName(updatedData.getFirstName());
        if (updatedData.getLastName() != null) user.setLastName(updatedData.getLastName());
        if (updatedData.getPhone() != null) user.setPhone(updatedData.getPhone());
        if (updatedData.getJobTitle() != null) user.setJobTitle(updatedData.getJobTitle());
        if (updatedData.getGender() != null) user.setGender(updatedData.getGender());
        if (updatedData.getDateOfJoining() != null) user.setDateOfJoining(updatedData.getDateOfJoining());

        if (updatedData.getDepartment() != null && updatedData.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(updatedData.getDepartment().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department",
                            updatedData.getDepartment().getId()));
            user.setDepartment(dept);
        }

        return userRepository.save(user);
    }

    @Transactional
    public User updateRole(Long id, User.Role role) {
        User user = getUserById(id);
        user.setRole(role);
        return userRepository.save(user);
    }

    @Transactional
    public void deactivateUser(Long id) {
        User user = getUserById(id);
        user.setIsActive(false);
        userRepository.save(user);
        log.info("User deactivated: {}", user.getEmail());
    }

    @Transactional
    public void activateUser(Long id) {
        User user = getUserById(id);
        user.setIsActive(true);
        userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = getUserById(id);
        user.setDeleted(true);
        user.setIsActive(false);
        userRepository.save(user);
        log.info("User soft-deleted: {}", user.getEmail());
    }

    @Transactional
    public User uploadAvatar(Long userId, MultipartFile file) {
        User user = getUserById(userId);
        String url = fileStorageService.store(file, "avatars");
        user.setAvatarUrl(url);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> getDepartmentLeaderboard(Long deptId, int limit) {
        return userRepository.findDepartmentLeaderboard(deptId,
                org.springframework.data.domain.PageRequest.of(0, limit));
    }

    @Transactional(readOnly = true)
    public List<User> getGlobalLeaderboard(int limit) {
        return userRepository.findLeaderboard(
                org.springframework.data.domain.PageRequest.of(0, limit));
    }
}
