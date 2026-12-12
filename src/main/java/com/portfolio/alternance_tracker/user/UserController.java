package com.portfolio.alternance_tracker.user;

import com.portfolio.alternance_tracker.user.dto.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse getUserDetails(@PathVariable Long id){
        return userService.giveUserDetails(id);
    }
}
