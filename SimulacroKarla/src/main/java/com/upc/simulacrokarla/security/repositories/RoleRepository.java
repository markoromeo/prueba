package com.upc.simulacrokarla.security.repositories;

import com.upc.simulacrokarla.security.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {

}
