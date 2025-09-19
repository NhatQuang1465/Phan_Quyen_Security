package com.ra.Phan_Quyen_Security.repo;

import com.ra.Phan_Quyen_Security.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User,Long>
{
    Optional<User> findByUserName(String userName);
    boolean existsByUsername(String userName);
}
