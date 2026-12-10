package com.portfolio.alternance_tracker.user;

import com.portfolio.alternance_tracker.user.dto.UserResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("api/user/{id}")
    public UserResponse getUserDetails(Long id){
        return userService.giveUserDetails(id);
    }
}
