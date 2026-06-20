package com.ram.student_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ram.student_management_system.Entity.UserEntity;

public interface UserIRepository extends JpaRepository<UserEntity,Long>{

}
