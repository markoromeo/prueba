package com.upc.simulacrokarla.security.services;

import com.upc.simulacrokarla.security.entities.Role;
import com.upc.simulacrokarla.security.entities.User;
import com.upc.simulacrokarla.security.repositories.RoleRepository;
import com.upc.simulacrokarla.security.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Transactional
    public void save(User user){userRepository.save(user);}
    @Transactional
    public void save(Role role) {roleRepository.save(role);}
    public Integer insertUserRol(Long user_id, Long rol_id){
        Integer result = 0;
        userRepository.insertUserRol(user_id, rol_id);
        return 1;
    }
}
