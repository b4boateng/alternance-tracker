package com.portfolio.alternance_tracker.user;

import com.portfolio.alternance_tracker.exception.ResourceNotFoundException;
import com.portfolio.alternance_tracker.user.dto.UserResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    private UserResponse toUserResponse(User user) {
        return new UserResponse(user.getUsername(), user.getEmail());
    }

    @Transactional(readOnly = true)
    public UserResponse giveUserDetails(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return toUserResponse(user);
    }
}


