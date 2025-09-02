package com.micro.Demo.repository;


import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.micro.Demo.persistence.entity.UserRoleEntity;
import com.micro.Demo.persistence.entity.UserEntity;


@Repository
public interface UserRoleRepository extends JpaRepository<UserRoleEntity, Long> {
List<UserRoleEntity> findByUser(UserEntity user);
void deleteByUser(UserEntity user);
}