package com.users.controller;


import com.users.Dto.LogOutRequestDto;
import com.users.Dto.LoginRequestDto;
import com.users.Dto.SignUp;
import com.users.Model.Token;
import com.users.Model.User;
import com.users.repository.TokenRepository;
import com.users.repository.UserRepository;
import com.users.service.UserService;
import jakarta.annotation.Nonnull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UsersController {
    UserService userService;
    TokenRepository tokenRepository;
    @Autowired
    public UsersController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/login")
    public Token login(@RequestBody LoginRequestDto loginRequestDto){
        String email=loginRequestDto.getEmail();
        String password=loginRequestDto.getPassword();

        return userService.login(email,password);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody LogOutRequestDto requestDto){
        userService.logout(requestDto.getToken());
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/signup")
    public User signup(@RequestBody SignUp request){
        String email=request.getEmail();
        String name=request.getName();
        String password=request.getPassword();

        return userService.signUp(name,email,password);
    }
    @PostMapping("/validate/{token}")
    public User validateToken(@PathVariable("token") @Nonnull String token){
        return userService.validateToken(token);
    }
}
