package com.test.middleterm.repository;

import com.test.middleterm.constant.RoleName;
import com.test.middleterm.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}