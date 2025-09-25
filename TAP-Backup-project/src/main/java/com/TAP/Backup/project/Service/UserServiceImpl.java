package com.TAP.Backup.project.Service;

import org.springframework.stereotype.Service;
import com.TAP.Backup.project.Entity.User;
import com.TAP.Backup.project.Repository.UserRepo;

@Service
public class UserServiceImpl implements UserService {
 private UserRepo userRepo;
 
public UserServiceImpl(UserRepo userRepo) {
	super();
	this.userRepo = userRepo;
}
	
@Override
public User saveUser(User user) {
   return userRepo.save(user);
 }
}
