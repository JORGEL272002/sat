package com.sat.repository;

import com.sat.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad User
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    
    Optional<User> findByUserName(String userName);
    
    Optional<User> findByEmail(String email);
    
    List<User> findByStatusTrue();
    
    boolean existsByUserName(String userName);
    
    boolean existsByEmail(String email);
}
