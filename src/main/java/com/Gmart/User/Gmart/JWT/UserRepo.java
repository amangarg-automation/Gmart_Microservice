package com.Gmart.User.Gmart.JWT;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepo extends JpaRepository<UserJwt,Long> {
    @Query(value="Select * from User_Jwt where username=:username",nativeQuery = true)
    Optional<UserJwt> getuserbyusername(@Param("username") String username);
}
