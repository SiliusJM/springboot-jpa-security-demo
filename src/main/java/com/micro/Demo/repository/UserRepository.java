package com.micro.Demo.repository;

import java.util.List;
import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.micro.Demo.persistence.entity.UserEntity;
import com.micro.Demo.enums.StatusEnum;


@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
Optional<UserEntity> findByUsernameAndStatus(String username, StatusEnum status);
Optional<UserEntity> findByUsername(String username);
boolean existsByUsername(String username);
List<UserEntity> findByStatusIn(List<StatusEnum> statuses);

}
