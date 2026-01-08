package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;

//import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    @Query(value = "SELECT * FROM users WHERE email = :email", nativeQuery = true)
//    User findByEmail(String email); // @Param(value = "email") write param if name in SQL and in the parameters are different
    // the same as above but "optional"
     Optional<User> findByEmail(String email);

    // the same as above JPQL
//    @Query(value = "SELECT u FROM User u WHERE u.email = :email")
//    User findByEmail(String email);

    // another type of query
    // https://docs.spring.io/spring-data/jpa/reference/repositories/query-keywords-reference.html
   // User findByEmailAndAgeAfterAndBirth(String email, Integer ageAfter, LocalDate birth);
}
