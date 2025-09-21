package com.claudistack.blog.controllers;

import com.claudistack.blog.dtos.user.CreateProfile;
import com.claudistack.blog.dtos.user.CreateUserRequest;
import com.claudistack.blog.dtos.user.UserDto;
import com.claudistack.blog.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    @GetMapping("")
    public ResponseEntity<List<UserDto>> fetchUsers() {
        return ResponseEntity.ok().body(userService.findAllUsers());
    }
    @GetMapping("{id}")
    public ResponseEntity<UserDto> fetchUserById(@PathVariable Long id) {
        return ResponseEntity.ok().body(userService.findUserById(id));
    }
    @GetMapping("/query")
    public ResponseEntity<UserDto> fetchUserByEmail(@RequestParam(value = "email") String email) {
        return ResponseEntity.ok().body(userService.findUserByEmail(email));
    }
    @PostMapping("")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody CreateUserRequest request) {
        var user = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    @PostMapping("/{id}/profile")
    public ResponseEntity<UserDto> createProfile(@PathVariable Long id, @RequestBody CreateProfile request) {
        var user = userService.createUserProfile(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
