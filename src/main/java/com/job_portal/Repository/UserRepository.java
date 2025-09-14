package com.job_portal.Repository;

import com.job_portal.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String UserEmail);
    Optional<User> findByUserName(String UserName);
}
