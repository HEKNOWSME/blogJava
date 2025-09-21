package com.claudistack.blog.services;

import com.claudistack.blog.dtos.user.CreateProfile;
import com.claudistack.blog.dtos.user.CreateUserRequest;
import com.claudistack.blog.dtos.user.UserDto;
import com.claudistack.blog.entities.Category;
import com.claudistack.blog.entities.Profile;
import com.claudistack.blog.entities.User;
import com.claudistack.blog.mappers.UserMapper;
import com.claudistack.blog.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserDto> findAllUsers() {
        List<UserDto> users = new ArrayList<>();
       userRepository.findAll()
               .forEach(u -> {
                    users.add(userMapper.toUserDto(u));
               });
       return users;
    }
    public UserDto findUserById(Long id) {
        var user = userRepository.findById(id).orElse(null);
        return userMapper.toUserDto(user);
    }
    public UserDto findUserByEmail(String email) {
        var user = userRepository.findByEmail(email).orElse(null);
        return userMapper.toUserDto(user);
    }
    public UserDto createUser(CreateUserRequest request) {
        var user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setProfile(null);
        userRepository.save(user);
        return userMapper.toUserDto(user);
    }
    public UserDto createUserProfile(Long user_id, CreateProfile request) {
        var user = userRepository.findById(user_id).orElseThrow(() -> new RuntimeException("User not found"));
        Profile hasProfile = user.getProfile();
        if (hasProfile != null) throw new RuntimeException("Profile already exists");
        Profile profile = new Profile();
        profile.setCity(request.getCity());
        profile.setPhone(request.getPhone());
        profile.setUser(user);
        user.setProfile(profile);
        userRepository.save(user);
        return userMapper.toUserDto(user);
    }
}
