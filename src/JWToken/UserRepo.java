package com.Gmart.User.Gmart.JWToken;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {
    @Query(value="select * from User where username=:username",nativeQuery=true)
    Optional<User> findbyusername(@Param("username") String username);

}
