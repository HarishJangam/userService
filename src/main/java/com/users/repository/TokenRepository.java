package com.users.repository;

import com.users.Model.Token;
import com.users.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token,Long> {
    Token  save(Token token);
    Optional<Token> findByValueAndDeleted(String token, boolean deleted);
    Optional<Token> findByValueAndDeletedAndExpiryTimeGreaterThan(String token, boolean deleted, Date expiryTime );
}
