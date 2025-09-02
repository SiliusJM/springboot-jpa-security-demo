
package com.micro.Demo.config;

import com.micro.Demo.enums.StatusEnum;
import com.micro.Demo.persistence.entity.UserEntity;
import com.micro.Demo.persistence.entity.UserRoleEntity;
import com.micro.Demo.repository.UserRepository;
import com.micro.Demo.repository.UserRoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, UserRoleRepository userRoleRepository,
            PasswordEncoder encoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                UserEntity admin = new UserEntity();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin"));
                admin.setEmail("admin@demo.com");
                admin.setEdad(30);
                admin.setDisabled(false);
                admin.setStatus(StatusEnum.ACTIVE);

                userRepository.save(admin);

                UserRoleEntity adminRole = new UserRoleEntity("ROLE_ADMIN", LocalDateTime.now(), admin);
                userRoleRepository.save(adminRole);

                admin.setRoles(List.of(adminRole));
                userRepository.save(admin);
            }

            if (!userRepository.existsByUsername("user")) {
                UserEntity user = new UserEntity();
                user.setUsername("user");
                user.setPassword(encoder.encode("user"));
                user.setEmail("user@demo.com");
                user.setEdad(25);
                user.setDisabled(false);
                user.setStatus(StatusEnum.ACTIVE);

                userRepository.save(user);

                UserRoleEntity userRole = new UserRoleEntity("ROLE_USER", LocalDateTime.now(), user);
                userRoleRepository.save(userRole);

                user.setRoles(List.of(userRole));
                userRepository.save(user);
            }

        };
    }
}