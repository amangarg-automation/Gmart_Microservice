package com.Gmart.User.Gmart;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Gmart_user,Long> {
    @Query(value="Select id from Gmart_user where username=:username",nativeQuery = true)
    Optional<Long> checkduplicateuser(@Param("username") String username);

    @Query(value="Select * from Gmart_user where username=:username and password=:password",nativeQuery = true)
    Gmart_user checkuser(@Param("username") String username, @Param("password") String password);
}
