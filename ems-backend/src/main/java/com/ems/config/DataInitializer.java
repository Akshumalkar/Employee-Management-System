package com.ems.config;

import com.ems.entity.Role;
import com.ems.entity.enums.RoleType;
import com.ems.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer
        implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        if(roleRepository.findByName(
                RoleType.ADMIN).isEmpty()) {

            roleRepository.save(
                    Role.builder()
                            .name(RoleType.ADMIN)
                            .build()
            );
        }

        if(roleRepository.findByName(
                RoleType.HR).isEmpty()) {

            roleRepository.save(
                    Role.builder()
                            .name(RoleType.HR)
                            .build()
            );
        }

        if(roleRepository.findByName(
                RoleType.EMPLOYEE).isEmpty()) {

            roleRepository.save(
                    Role.builder()
                            .name(RoleType.EMPLOYEE)
                            .build()
            );
        }
    }
}