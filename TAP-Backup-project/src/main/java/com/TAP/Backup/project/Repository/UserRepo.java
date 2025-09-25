package com.TAP.Backup.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TAP.Backup.project.Entity.User;

public interface UserRepo extends JpaRepository<User, Integer> {

}
