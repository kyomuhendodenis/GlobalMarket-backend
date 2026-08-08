package com.globalmarket.backend.service;
import com.globalmarket.backend.dto.LoginRequest;
import com.globalmarket.backend.dto.RegisterRequest;
import com.globalmarket.backend.model.User;
import com.globalmarket.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("CUSTOMER");

        return userRepository.save(user);
    }
    public User login(LoginRequest request){

    User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(
                () -> new RuntimeException("User not found")
            );


    if(!passwordEncoder.matches(
            request.getPassword(),
            user.getPassword()
    )){
        throw new RuntimeException("Wrong password");
    }


    return user;
}
}