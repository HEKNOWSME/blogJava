package com.claudistack.blog.controllers;

import com.claudistack.blog.dtos.user.CreateProfile;
import com.claudistack.blog.dtos.user.CreateUserRequest;
import com.claudistack.blog.dtos.user.UpdateUser;
import com.claudistack.blog.dtos.user.UserDto;
import com.claudistack.blog.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @PatchMapping("/{id}/profile")
    public ResponseEntity<UserDto> createProfile(@PathVariable Long id, @Valid @RequestBody CreateProfile request) {
        var user = userService.createUserProfile(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    @PutMapping("{id}")
    public ResponseEntity<UserDto>  updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUser request) {
        var userDto = userService.updateUser(id, request);
        return new ResponseEntity<>(userDto, HttpStatus.OK);

    }
    @DeleteMapping("{id}")
    public ResponseEntity<UserDto> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
