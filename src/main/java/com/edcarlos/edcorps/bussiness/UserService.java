package com.edcarlos.edcorps.bussiness;

import java.util.List;
import java.util.Optional;

import com.edcarlos.edcorps.infrastructure.entities.User;
import com.edcarlos.edcorps.infrastructure.repository.UserRepository;

public class UserService {
  
  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User saveUser(User user){
    return userRepository.save(user);
  }

  public List<User> findAllUser(){
    return userRepository.findAll();
  }

  public User updateUser(User user){
    Optional<User> hasUser = userRepository.findById(user.getId());

    if(hasUser.isPresent()){
      return userRepository.save(user);
    }

    return new User();
  }

  public void deleteUser(String id){
    userRepository.deleteById(id);
  }
}
