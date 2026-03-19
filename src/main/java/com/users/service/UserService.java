package com.users.service;

import com.users.Model.Token;
import com.users.Model.User;
import com.users.repository.TokenRepository;
import com.users.repository.UserRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

@Service
public class UserService {

    private BCryptPasswordEncoder bCryptPasswordEncoder;
    UserRepository userRepository;
    TokenRepository tokenRepository;
    @Autowired
    public UserService(UserRepository userRepository , BCryptPasswordEncoder bCryptPasswordEncoder, TokenRepository tokenRepository){
            this.bCryptPasswordEncoder=bCryptPasswordEncoder;
            this.userRepository=userRepository;
            this.tokenRepository=tokenRepository;
    }

    public User signUp(String name ,String email,String password){

        User u=new User();
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        u.setName(name);
        u.setEmail(email);
        u.setHashPassword(bCryptPasswordEncoder.encode(password));
        User user=userRepository.save(u);
    return user;
    }

    public Token login(String email, String password){
        Optional<User> optionalUser=userRepository.findByEmail(email);
        if(optionalUser.isEmpty()){
//            user not exist
            return null;
        }
        User user=optionalUser.get();
        if(!bCryptPasswordEncoder.matches(password,user.getHashPassword())){
            //password not matched
            return null;
        }

        LocalDate localDate = LocalDate.now();
        Date presentDate=Date.valueOf(localDate);
        LocalDate afterDate = LocalDate.now().plusDays(30);
        Date finaleDate= Date.valueOf(afterDate); // Convert LocalDate → java.sql.Date

        Token token=new Token();
        token.setUser(user);
        token.setExpiryTime(finaleDate);
        token.setValue(RandomStringUtils.randomAlphanumeric(128));
        tokenRepository.save(token);
        return token;
    }
    public void logout(@RequestBody String token1){
        Optional<Token> token=tokenRepository.findByValueAndDeleted(token1,false);
        if(token.isEmpty()){
            return;
        }
        Token toke=token.get();
        toke.setDeleted(true);
        tokenRepository.save(toke);
    }
    public User validateToken(String token){
       Optional<Token>tkn= tokenRepository.findByValueAndDeletedAndExpiryTimeGreaterThan(token , false,new Date(System.currentTimeMillis()));
       if(tkn.isEmpty()){
           return null;
       }
       User user=tkn.get().getUser();
       return user;
    }
}
